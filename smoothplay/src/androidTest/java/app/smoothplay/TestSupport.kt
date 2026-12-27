package app.smoothplay

import android.Manifest
import android.app.Activity
import android.app.Application
import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.ContextCompat
import androidx.test.platform.app.InstrumentationRegistry
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/** Shared helpers for instrumentation tests: permission, MediaStore seeding, activity waits. */
object TestSupport {
  fun grantMediaPermission(context: Context) {
    val permission =
      if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_VIDEO
      else Manifest.permission.READ_EXTERNAL_STORAGE
    if (ContextCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
      InstrumentationRegistry.getInstrumentation().uiAutomation.grantRuntimePermission(
        context.packageName,
        permission,
      )
    }
  }

  /** Inserts the bundled tiny sample.mp4 as a MediaStore video owned by the test app. */
  fun seedVideo(context: Context): Long {
    val resolver = context.contentResolver
    // Remove leftovers from a previously killed run so the display name is
    // not auto-renamed to "smoothplay_test (1).mp4" (ambiguous matchers).
    runCatching {
      resolver.delete(
        MediaStore.Video.Media.EXTERNAL_CONTENT_URI,
        "${MediaStore.Video.Media.DISPLAY_NAME} LIKE ?",
        arrayOf("smoothplay_test%"),
      )
    }
    val values =
      ContentValues().apply {
        put(MediaStore.Video.Media.DISPLAY_NAME, "smoothplay_test.mp4")
        put(MediaStore.Video.Media.MIME_TYPE, "video/mp4")
        put(MediaStore.Video.Media.RELATIVE_PATH, Environment.DIRECTORY_MOVIES)
        put(MediaStore.Video.Media.IS_PENDING, 1)
      }
    val uri =
      resolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, values)
        ?: error("MediaStore insert failed")
    val testContext = InstrumentationRegistry.getInstrumentation().context
    val bytes = testContext.assets.open("sample.mp4").use { it.readBytes() }
    resolver.openOutputStream(uri)?.use { it.write(bytes) } ?: error("openOutputStream failed")
    values.clear()
    values.put(MediaStore.Video.Media.IS_PENDING, 0)
    resolver.update(uri, values, null, null)
    return ContentUris.parseId(uri)
  }

  fun deleteVideo(context: Context, id: Long) {
    val uri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id)
    runCatching { context.contentResolver.delete(uri, null, null) }
  }

  /** Waits until an activity of [type] is resumed; returns it, or null on timeout. */
  fun <T : Activity> awaitResumed(context: Context, type: Class<T>, timeoutMs: Long = 20_000): T? {
    val latch = CountDownLatch(1)
    val found = AtomicReference<T?>()
    val callback =
      object : Application.ActivityLifecycleCallbacks {
        override fun onActivityResumed(activity: Activity) {
          if (type.isInstance(activity)) {
            @Suppress("UNCHECKED_CAST")
            found.set(activity as T)
            latch.countDown()
          }
        }

        override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}

        override fun onActivityStarted(activity: Activity) {}

        override fun onActivityPaused(activity: Activity) {}

        override fun onActivityStopped(activity: Activity) {}

        override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}

        override fun onActivityDestroyed(activity: Activity) {}
      }
    val app = context.applicationContext as Application
    app.registerActivityLifecycleCallbacks(callback)
    return try {
      if (latch.await(timeoutMs, TimeUnit.MILLISECONDS)) found.get() else null
    } finally {
      app.unregisterActivityLifecycleCallbacks(callback)
    }
  }
}

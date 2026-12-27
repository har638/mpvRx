package app.smoothplay

import android.content.Intent
import android.view.ViewGroup
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.CoreMatchers.containsString
import org.junit.After
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Regression test for the shipped bug where tapping a video built the player
 * intent but never called startActivity, so the player never opened.
 */
@RunWith(AndroidJUnit4::class)
class TapOpensPlayerTest {
  private var seededId: Long = -1L

  @After
  fun tearDown() {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    if (seededId >= 0) TestSupport.deleteVideo(context, seededId)
  }

  /**
   * Runs [block] on a daemon worker; returns its error, or an AssertionError
   * if it does not finish within [timeoutMs]. Converts "main thread wedged
   * in native code" hangs into fast, labelled failures.
   */
  private fun runBounded(timeoutMs: Long, block: () -> Unit): Throwable? {
    val latch = CountDownLatch(1)
    val error = AtomicReference<Throwable?>()
    val t = Thread {
      try {
        block()
      } catch (e: Throwable) {
        error.set(e)
      } finally {
        latch.countDown()
      }
    }
    t.isDaemon = true
    t.start()
    return if (latch.await(timeoutMs, TimeUnit.MILLISECONDS)) {
      error.get()
    } else {
      AssertionError("did not return within ${timeoutMs}ms (main thread wedged?)")
    }
  }

  @Test
  fun tappingVideoRow_opensPlayerActivity() {
    val instrumentation = InstrumentationRegistry.getInstrumentation()
    val context = instrumentation.targetContext
    TestSupport.grantMediaPermission(context)
    seededId = TestSupport.seedVideo(context)

    val scenario =
      ActivityScenario.launch<VideoListActivity>(
        Intent(context, VideoListActivity::class.java)
          .putExtra(VideoListActivity.EXTRA_BUCKET_ID, MediaQuery.ALL_VIDEOS_BUCKET)
          .putExtra(VideoListActivity.EXTRA_TITLE, "All videos")
      )
    try {
      val rowTitle =
        allOf(withId(R.id.video_name), withText(containsString("smoothplay_test")))
      val checkErr = runBounded(20_000) { onView(rowTitle).check(matches(isDisplayed())) }
      if (checkErr != null) throw checkErr

      // Deliberately NOT Espresso's perform(click()): Espresso waits for main
      // looper idle after performing, and the started PlayerActivity's mpv
      // property events keep the looper busy forever, hanging the test.
      // performClick() on the row invokes its OnClickListener synchronously.
      val clickErr = runBounded(15_000) {
        scenario.onActivity { activity ->
          val list = activity.findViewById<ViewGroup>(R.id.videos)
          var clicked = false
          for (i in 0 until list.childCount) {
            val row = list.getChildAt(i)
            val name = row.findViewById<TextView>(R.id.video_name)
            if (name?.text?.contains("smoothplay_test") == true) {
              row.performClick()
              clicked = true
              break
            }
          }
          assertTrue("seeded video row not found in list", clicked)
        }
      }
      if (clickErr != null) throw clickErr

      // No Espresso assertions inside the player on purpose: mpv posts property
      // events constantly, so the main looper never goes idle there.
      val player = TestSupport.awaitResumed(context, PlayerActivity::class.java, 20_000)
      assertNotNull("PlayerActivity never resumed after tapping a video", player)

      // Give playback a moment. A crash would kill the process and fail the run.
      Thread.sleep(3_000)
      assertFalse("PlayerActivity should still be alive", player!!.isFinishing)
      // Best-effort cleanup only: if the player's main thread is wedged in
      // native init, an unbounded runOnMainSync here would hang the suite.
      runBounded(10_000) { instrumentation.runOnMainSync { player.finish() } }
    } finally {
      runBounded(10_000) { scenario.close() }
    }
  }
}

package app.smoothplay

import android.content.ContentResolver
import android.content.ContentUris
import android.net.Uri
import android.provider.MediaStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** One folder (MediaStore bucket) as shown on the home screen. */
data class FolderEntry(
  val bucketId: Long,
  val name: String,
  val count: Int,
  val lastModified: Long,
)

/** One video row. [uri] always works; [path] may be null under scoped storage. */
data class VideoEntry(
  val id: Long,
  val name: String,
  val durationMs: Long,
  val sizeBytes: Long,
  val dateModified: Long,
) {
  val uri: Uri
    get() = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id)
}

enum class VideoSort { NAME, DATE, SIZE }

/**
 * Reads Android's own media index (MediaStore) instead of scanning storage: the index
 * already knows every video, so folder/video lists load without directory walks,
 * thumbnail generation or background work. Call from a background thread.
 */
object MediaQuery {
  const val ALL_VIDEOS_BUCKET: Long = -1L

  private val projection =
    arrayOf(
      MediaStore.Video.Media._ID,
      MediaStore.Video.Media.DISPLAY_NAME,
      MediaStore.Video.Media.BUCKET_ID,
      MediaStore.Video.Media.BUCKET_DISPLAY_NAME,
      MediaStore.Video.Media.DURATION,
      MediaStore.Video.Media.SIZE,
      MediaStore.Video.Media.DATE_MODIFIED,
    )

  fun folders(resolver: ContentResolver): List<FolderEntry> {
    val byBucket = LinkedHashMap<Long, FolderEntry>()
    query(resolver, selection = null, selectionArgs = null, sortOrder = null) { c ->
      val id = c.getLong(0)
      val bucketId = c.getLong(2)
      val bucketName = c.getString(3)?.takeIf { it.isNotBlank() } ?: "Unknown folder"
      val modified = c.getLong(6)
      val existing = byBucket[bucketId]
      byBucket[bucketId] =
        if (existing == null) {
          FolderEntry(bucketId, bucketName, count = 1, lastModified = modified)
        } else {
          existing.copy(count = existing.count + 1, lastModified = maxOf(existing.lastModified, modified))
        }
      @Suppress("UNUSED_EXPRESSION")
      id
    }
    val allCount = byBucket.values.sumOf { it.count }
    val lastModified = byBucket.values.maxOfOrNull { it.lastModified } ?: 0L
    val result = byBucket.values.toMutableList()
    result.add(0, FolderEntry(ALL_VIDEOS_BUCKET, "All videos", allCount, lastModified))
    return result.sortedWith(compareBy<FolderEntry> { it.bucketId != ALL_VIDEOS_BUCKET }.thenBy { it.name.lowercase() })
  }

  fun videos(resolver: ContentResolver, bucketId: Long, sort: VideoSort): List<VideoEntry> {
    val orderBy =
      when (sort) {
        VideoSort.NAME -> "${MediaStore.Video.Media.DISPLAY_NAME} ASC"
        VideoSort.DATE -> "${MediaStore.Video.Media.DATE_MODIFIED} DESC"
        VideoSort.SIZE -> "${MediaStore.Video.Media.SIZE} DESC"
      }
    val selection =
      if (bucketId == ALL_VIDEOS_BUCKET) null else "${MediaStore.Video.Media.BUCKET_ID} = ?"
    val args = if (bucketId == ALL_VIDEOS_BUCKET) null else arrayOf(bucketId.toString())
    val out = ArrayList<VideoEntry>()
    query(resolver, selection, args, orderBy) { c ->
      out.add(
        VideoEntry(
          id = c.getLong(0),
          name = c.getString(1) ?: "Video ${c.getLong(0)}",
          durationMs = c.getLong(4),
          sizeBytes = c.getLong(5),
          dateModified = c.getLong(6),
        )
      )
    }
    return out
  }

  /** Real file path for a MediaStore id, or null when scoped storage hides it. */
  fun resolvePath(resolver: ContentResolver, id: Long): String? {
    val uri = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id)
    return try {
      resolver.query(uri, arrayOf(MediaStore.MediaColumns.DATA), null, null, null)?.use { c ->
        if (c.moveToFirst()) c.getString(0) else null
      }
    } catch (e: Exception) {
      null
    }
  }

  private inline fun query(
    resolver: ContentResolver,
    selection: String?,
    selectionArgs: Array<String>?,
    sortOrder: String?,
    onRow: (android.database.Cursor) -> Unit,
  ) {
    try {
      resolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, projection, selection, selectionArgs, sortOrder)
        ?.use { c ->
          while (c.moveToNext()) onRow(c)
        }
    } catch (e: Exception) {
      // No permission / no media: callers show their empty state.
    }
  }
}

/** Small shared label formatters (no locale-heavy work on the scroll path). */
object Fmt {
  private val dateFormat = SimpleDateFormat("d MMM yyyy", Locale.getDefault())

  fun durationMs(ms: Long): String = if (ms <= 0) "--:--" else durationSec(ms / 1000.0)

  fun durationSec(totalSec: Double): String {
    if (!totalSec.isFinite() || totalSec <= 0) return "0:00"
    val s = totalSec.toLong()
    val h = s / 3600
    val m = (s % 3600) / 60
    val sec = s % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, sec) else "%d:%02d".format(m, sec)
  }

  fun size(bytes: Long): String =
    when {
      bytes <= 0L -> ""
      bytes < 1024L -> "$bytes B"
      bytes < 1024L * 1024L -> "${bytes / 1024} KB"
      bytes < 1024L * 1024L * 1024L -> "${(bytes / 1024.0 / 1024.0 * 10).toInt() / 10.0} MB"
      else -> "${(bytes / 1024.0 / 1024.0 / 1024.0 * 10).toInt() / 10.0} GB"
    }

  fun date(tsSec: Long): String = if (tsSec <= 0) "" else dateFormat.format(Date(tsSec * 1000L))
}

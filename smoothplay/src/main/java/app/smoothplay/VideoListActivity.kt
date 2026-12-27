package app.smoothplay

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/** Videos inside one folder (or all videos), text-only rows, sortable, tap to play. */
class VideoListActivity : AppCompatActivity() {
  private val adapter = VideoAdapter { video -> openVideo(video) }
  private var bucketId: Long = MediaQuery.ALL_VIDEOS_BUCKET
  private var sort: VideoSort = VideoSort.NAME
  private var videos: List<VideoEntry> = emptyList()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_videos)

    bucketId = intent.getLongExtra(EXTRA_BUCKET_ID, MediaQuery.ALL_VIDEOS_BUCKET)
    val title = intent.getStringExtra(EXTRA_TITLE) ?: getString(R.string.title_videos)
    findViewById<TextView>(R.id.folder_title).text = title

    val list = findViewById<RecyclerView>(R.id.videos)
    list.layoutManager = LinearLayoutManager(this)
    list.adapter = adapter
    list.setHasFixedSize(true)

    val sortButton = findViewById<Button>(R.id.sort_button)
    sortButton.text = sortLabel(sort)
    sortButton.setOnClickListener { showSortPicker() }

    loadVideos()
  }

  override fun onResume() {
    super.onResume()
    if (videos.isNotEmpty()) loadVideos()
  }

  private fun loadVideos() {
    val status = findViewById<TextView>(R.id.videos_status)
    val bucket = bucketId
    val currentSort = sort
    Thread {
      val result = MediaQuery.videos(contentResolver, bucket, currentSort)
      runOnUiThread {
        videos = result
        adapter.submit(result) { index ->
          val video = result[index]
          val ids = result.map { it.id }
          startActivity(
            PlayerActivity.playVideoIntent(this@VideoListActivity, video.uri, ids, index)
          )
        }
        if (result.isEmpty()) {
          status.text = "No videos in this folder."
          status.visibility = View.VISIBLE
        } else {
          status.visibility = View.GONE
        }
      }
    }.start()
  }

  private fun openVideo(video: VideoEntry) {
    val index = videos.indexOfFirst { it.id == video.id }
    val ids = videos.map { it.id }
    startActivity(PlayerActivity.playVideoIntent(this, video.uri, ids, maxOf(index, 0)))
  }

  private fun showSortPicker() {
    val options = VideoSort.entries
    AlertDialog.Builder(this)
      .setTitle("Sort by")
      .setSingleChoiceItems(options.map { sortLabel(it) }.toTypedArray(), sort.ordinal) { dialog, which ->
        sort = options[which]
        findViewById<Button>(R.id.sort_button).text = sortLabel(sort)
        dialog.dismiss()
        loadVideos()
      }
      .setNegativeButton("Cancel", null)
      .show()
  }

  private fun sortLabel(value: VideoSort): String =
    when (value) {
      VideoSort.NAME -> "Name A–Z"
      VideoSort.DATE -> "Newest"
      VideoSort.SIZE -> "Largest"
    }

  private class VideoAdapter(private val onClick: (VideoEntry) -> Unit) :
    RecyclerView.Adapter<VideoAdapter.ViewHolder>() {
    private var items: List<VideoEntry> = emptyList()
    private var onPlay: ((Int) -> Unit)? = null

    fun submit(newItems: List<VideoEntry>, onPlay: (Int) -> Unit) {
      items = newItems
      this.onPlay = onPlay
      notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      val view = LayoutInflater.from(parent.context).inflate(R.layout.item_video, parent, false)
      // Reads this adapter's current onPlay at click time, so re-sorts stay correct.
      return ViewHolder(view) { pos ->
        val play = onPlay
        if (play != null) play.invoke(pos) else onClick.invoke(items[pos])
      }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(items[position])

    override fun getItemCount(): Int = items.size

    class ViewHolder(
      itemView: View,
      clickAt: (Int) -> Unit,
    ) : RecyclerView.ViewHolder(itemView) {
      private val name: TextView = itemView.findViewById(R.id.video_name)
      private val sub: TextView = itemView.findViewById(R.id.video_sub)

      init {
        itemView.setOnClickListener {
          val pos = bindingAdapterPosition
          if (pos != RecyclerView.NO_POSITION) clickAt.invoke(pos)
        }
      }

      fun bind(video: VideoEntry) {
        name.text = video.name
        sub.text =
          listOf(Fmt.durationMs(video.durationMs), Fmt.size(video.sizeBytes), Fmt.date(video.dateModified))
            .filter { it.isNotEmpty() }
            .joinToString(" • ")
      }
    }
  }

  companion object {
    const val EXTRA_BUCKET_ID = "bucket_id"
    const val EXTRA_TITLE = "title"
  }
}


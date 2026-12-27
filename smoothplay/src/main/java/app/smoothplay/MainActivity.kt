package app.smoothplay

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/** Home: folders-first list from MediaStore, plus an "open link" escape hatch. */
class MainActivity : AppCompatActivity() {
  private val foldersAdapter = FolderAdapter { folder -> openFolder(folder) }
  private var loaded = false

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    val list = findViewById<RecyclerView>(R.id.folders)
    list.layoutManager = LinearLayoutManager(this)
    list.adapter = foldersAdapter
    list.setHasFixedSize(true)

    findViewById<Button>(R.id.open_link).setOnClickListener { showLinkDialog() }
    findViewById<Button>(R.id.settings_button).setOnClickListener {
      startActivity(Intent(this, SettingsActivity::class.java))
    }

    val permission =
      if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_VIDEO
      else Manifest.permission.READ_EXTERNAL_STORAGE
    if (checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED) {
      loadFolders()
    } else {
      requestPermissions(arrayOf(permission), REQUEST_PERMISSION)
      showStatus(getString(R.string.perm_needed))
    }
  }

  override fun onResume() {
    super.onResume()
    // Refresh counts when returning from the player/deleting files elsewhere.
    if (loaded && checkSelfPermission(permissionName()) == PackageManager.PERMISSION_GRANTED) {
      loadFolders()
    }
  }

  override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
    super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    if (requestCode == REQUEST_PERMISSION) {
      if (grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
        loadFolders()
      } else {
        showStatus(getString(R.string.perm_needed))
      }
    }
  }

  private fun permissionName(): String =
    if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_VIDEO
    else Manifest.permission.READ_EXTERNAL_STORAGE

  private fun loadFolders() {
    val status = findViewById<TextView>(R.id.folders_status)
    Thread {
      val folders = MediaQuery.folders(contentResolver)
      runOnUiThread {
        loaded = true
        foldersAdapter.submit(folders)
        if (folders.isEmpty() || (folders.size == 1 && folders[0].count == 0)) {
          showStatus("No videos found on this device yet.")
        } else {
          status.visibility = View.GONE
        }
      }
    }.start()
  }

  private fun showStatus(text: String) {
    val status = findViewById<TextView>(R.id.folders_status)
    status.text = text
    status.visibility = View.VISIBLE
  }

  private fun openFolder(folder: FolderEntry) {
    val intent =
      Intent(this, VideoListActivity::class.java).apply {
        putExtra(VideoListActivity.EXTRA_BUCKET_ID, folder.bucketId)
        putExtra(VideoListActivity.EXTRA_TITLE, folder.name)
      }
    startActivity(intent)
  }

  private fun showLinkDialog() {
    val edit =
      EditText(this).apply {
        hint = getString(R.string.link_hint)
        importantForAutofill = View.IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS
        isSingleLine = true
      }
    AlertDialog.Builder(this)
      .setTitle(getString(R.string.open_link))
      .setView(edit)
      .setPositiveButton("Play", null)
      .setNegativeButton("Cancel", null)
      .create()
      .also { dialog ->
        dialog.setOnShowListener {
          dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
            val url = edit.text?.toString()?.trim().orEmpty()
            if (url.startsWith("http://") || url.startsWith("https://")) {
              dialog.dismiss()
              startActivity(
                Intent(this, PlayerActivity::class.java).setData(android.net.Uri.parse(url))
              )
            } else {
              Toast.makeText(this, "Paste a link starting with http:// or https://", Toast.LENGTH_SHORT).show()
            }
          }
        }
      }
      .show()
  }

  private class FolderAdapter(private val onClick: (FolderEntry) -> Unit) :
    RecyclerView.Adapter<FolderAdapter.ViewHolder>() {
    private var items: List<FolderEntry> = emptyList()

    fun submit(newItems: List<FolderEntry>) {
      items = newItems
      notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): ViewHolder {
      val view =
        android.view.LayoutInflater.from(parent.context).inflate(R.layout.item_folder, parent, false)
      return ViewHolder(view, onClick) { items[it] }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(items[position])

    override fun getItemCount(): Int = items.size

    class ViewHolder(
      itemView: View,
      private val onClick: (FolderEntry) -> Unit,
      private val itemAt: (Int) -> FolderEntry,
    ) : RecyclerView.ViewHolder(itemView) {
      private val name: TextView = itemView.findViewById(R.id.folder_name)
      private val sub: TextView = itemView.findViewById(R.id.folder_sub)

      init {
        itemView.setOnClickListener {
          val pos = bindingAdapterPosition
          if (pos != RecyclerView.NO_POSITION) onClick(itemAt(pos))
        }
      }

      fun bind(folder: FolderEntry) {
        name.text = folder.name
        sub.text =
          buildString {
            append(folder.count)
            append(if (folder.count == 1) " video" else " videos")
            Fmt.date(folder.lastModified).takeIf { it.isNotEmpty() }?.let {
              append(" • ")
              append(it)
            }
          }
      }
    }
  }

  private companion object {
    const val REQUEST_PERMISSION = 42
  }
}

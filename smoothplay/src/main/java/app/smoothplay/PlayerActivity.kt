package app.smoothplay

import android.content.ContentUris
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.provider.MediaStore
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.SurfaceHolder
import android.view.SurfaceView
import android.view.View
import android.view.ViewConfiguration
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.webkit.MimeTypeMap
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import `is`.xyz.mpv.MPVLib
import `is`.xyz.mpv.MPVNode
import java.io.File
import java.io.FileInputStream
import java.net.URLDecoder
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * The player: one libmpv instance, big Prev/Play/Next buttons, a seek bar and
 * touch gestures (double-tap sides seek, swipe seeks, vertical swipe drives
 * volume/brightness, pinch zooms). Battery-first mpv options are set once in
 * [initMpv]: hardware decode with software fallback, small cache, keyframe
 * seeking, no shaders/HDR/Vulkan.
 */
class PlayerActivity : AppCompatActivity() {
  private lateinit var surfaceView: SurfaceView
  private lateinit var seekBar: SeekBar
  private lateinit var timeCur: TextView
  private lateinit var timeDur: TextView
  private lateinit var titleText: TextView
  private lateinit var btnPlay: Button
  private lateinit var topBar: View
  private lateinit var bottomBar: View
  private lateinit var centerFeedback: TextView

  private val handler = Handler(Looper.getMainLooper())
  private lateinit var resume: ResumeStore
  private var audioManager: AudioManager? = null
  private val windowController by lazy { WindowInsetsControllerCompat(window, window.decorView) }

  // Playback state (main thread only, except observer callbacks which post here).
  private var mpvCreated = false
  private var surfaceReady = false
  private var pendingLoad = false
  private var fileLoaded = false
  private var paused = true
  private var scrubbing = false
  private var currentPosSec = 0.0
  private var currentDurSec = 0.0
  private var resumePosSec = 0f
  private var currentKey = ""
  private var currentName = ""
  private var consecutiveFailures = 0
  private var eofAdvanceHandled = false
  private var autoPausedByLifecycle = false
  private var controlsVisible = true
  private var subtitleDialog: AlertDialog? = null
  private var errorDialog: AlertDialog? = null
  private lateinit var settings: SettingsStore
  private var ladder: List<OutputConfig> =
    PlaybackLadder.ladderFor(VideoOutputSetting.AUTO, DecoderSetting.AUTO)
  private var ladderIndex = 0
  private var currentPlayable: String? = null
  private var videoParamsSeen = false
  private var loadHealthy = false
  private val audioExtensions = setOf("mp3", "aac", "m4a", "wav", "flac", "ogg", "opus", "oga")

  // Playlist: either local video ids (browser mode) or playable URLs (links/m3u).
  private var ids: LongArray? = null
  private var urls: MutableList<String> = mutableListOf()
  private var index = 0

  // Gestures.
  private enum class GestureMode { NONE, SEEK, VOLUME, BRIGHTNESS }
  private var gestureMode = GestureMode.NONE
  private var downX = 0f
  private var downY = 0f
  private var downTime = 0L
  private var gestureStartPos = 0.0
  private var gestureStartVolume = 0
  private var gestureStartBrightness = 0.5f
  private var lastSeekCommanded = -1.0
  private var holdSeekDir = 0
  private var lastTapTime = 0L
  private var lastTapX = 0f
  private var currentZoom = 0.0
  private var touchSlopPx = 24f

  private val pinchListener =
    object : ScaleGestureDetector.SimpleOnScaleGestureListener() {
      override fun onScale(detector: ScaleGestureDetector): Boolean {
        if (!mpvCreated) return false
        currentZoom = (currentZoom + (detector.scaleFactor - 1.0)).coerceIn(-1.0, 4.0)
        try {
          safeCommand("set", "video-zoom", String.format(Locale.US, "%.3f", currentZoom))
        } catch (e: Exception) {
          // mpv not ready yet; zoom applies to the next pinch.
        }
        return true
      }
    }
  private val scaleDetector by lazy { ScaleGestureDetector(this, pinchListener) }

  private val observer =
    object : MPVLib.EventObserver {
      override fun eventProperty(property: String) {}

      override fun eventProperty(property: String, value: Long) {}

      override fun eventProperty(property: String, value: Boolean) {
        when (property) {
          "pause" ->
            runOnUiThread {
              paused = value
              syncPlayButton()
              if (paused) showControls(autoHide = false) else scheduleAutoHide()
            }
          // With keep-open the player never emits a natural END_FILE at EOF,
          // so auto-advance keys off this flag instead (once per file).
          "eof-reached" ->
            if (value) {
              runOnUiThread {
                if (!eofAdvanceHandled) {
                  eofAdvanceHandled = true
                  if (settings.autoNext && index + 1 < playlistSize()) playIndex(index + 1, fromEndOfFile = true)
                }
              }
            }
        }
      }

      override fun eventProperty(property: String, value: String) {}

      override fun eventProperty(property: String, value: Double) {
        when (property) {
          "time-pos" ->
            runOnUiThread {
              currentPosSec = value
              if (!scrubbing) updateSeekUi()
            }
          "duration" ->
            runOnUiThread {
              currentDurSec = value
              timeDur.text = Fmt.durationSec(value)
              updateSeekUi()
            }
        }
      }

      override fun eventProperty(property: String, value: MPVNode) {
        if (property == "video-params") {
          runOnUiThread {
            videoParamsSeen = true
            loadHealthy = true
            handler.removeCallbacks(videoWatchdogRunnable)
          }
        }
      }

      override fun event(eventId: Int, data: MPVNode) = onMpvEvent(eventId, data)
    }

  private val surfaceCallback =
    object : SurfaceHolder.Callback {
      override fun surfaceCreated(holder: SurfaceHolder) {
        surfaceReady = true
        if (mpvCreated) attachSurface(holder)
      }

      override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {}

      override fun surfaceDestroyed(holder: SurfaceHolder) {
        surfaceReady = false
        if (mpvCreated) {
          try {
            MPVLib.detachSurface()
          } catch (e: Exception) {
            // Already gone; nothing to detach.
          }
        }
      }
    }

  private val hideControlsRunnable = Runnable { if (!paused) hideControls() }
  private val loadWatchdogRunnable = Runnable {
    if (pendingLoad && !fileLoaded) failCurrentLoad("Timed out waiting for the file to open")
  }
  private val videoWatchdogRunnable = Runnable {
    if (fileLoaded && !videoParamsSeen && !isAudioOnlyCurrent()) {
      failCurrentLoad("The decoder produced no video output")
    }
  }
  private val hideFeedbackRunnable = Runnable { centerFeedback.visibility = View.GONE }
  private val singleTapRunnable = Runnable { toggleControls() }
  private val longPressRunnable =
    Runnable {
      if (gestureMode == GestureMode.NONE && !scaleDetector.isInProgress) {
        holdSeekDir = if (downX < rootWidth() / 2f) -1 else 1
        if (fileLoaded) handler.post(holdTickRunnable)
      }
    }
  private val holdTickRunnable =
    object : Runnable {
      override fun run() {
        if (holdSeekDir == 0 || !fileLoaded) return
        seekRelative(holdSeekDir * maxOf(2.0, settings.seekStepSeconds / 2.0))
        handler.postDelayed(this, 220L)
      }
    }

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    settings = SettingsStore(this)
    rebuildLadder()
    setContentView(R.layout.player)
    if (settings.keepScreenOn) {
      window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }
    windowController.systemBarsBehavior =
      WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    touchSlopPx = ViewConfiguration.get(this).scaledTouchSlop.toFloat()
    resume = ResumeStore(this)
    audioManager = getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    surfaceView = findViewById(R.id.surface)
    seekBar = findViewById(R.id.seek)
    timeCur = findViewById(R.id.time_cur)
    timeDur = findViewById(R.id.time_dur)
    titleText = findViewById(R.id.title)
    btnPlay = findViewById(R.id.btn_play)
    topBar = findViewById(R.id.top_bar)
    bottomBar = findViewById(R.id.bottom_bar)
    centerFeedback = findViewById(R.id.center_feedback)

    findViewById<Button>(R.id.btn_prev).setOnClickListener { onPrevPressed() }
    findViewById<Button>(R.id.btn_next).setOnClickListener { onNextPressed() }
    findViewById<Button>(R.id.btn_subs).setOnClickListener { showSubtitleDialog() }
    btnPlay.setOnClickListener {
      if (fileLoaded || pendingLoad) {
        togglePlay()
        showControls(autoHide = !paused)
      }
    }

    seekBar.max = 1000
    seekBar.setOnSeekBarChangeListener(
      object : SeekBar.OnSeekBarChangeListener {
        override fun onStartTrackingTouch(seekBar: SeekBar) {
          scrubbing = true
          handler.removeCallbacks(hideControlsRunnable)
        }

        override fun onProgressChanged(seekBar: SeekBar, progress: Int, fromUser: Boolean) {
          if (fromUser && currentDurSec > 0) {
            timeCur.text = Fmt.durationSec(progress / 1000.0 * currentDurSec)
          }
        }

        override fun onStopTrackingTouch(seekBar: SeekBar) {
          scrubbing = false
          if (fileLoaded && currentDurSec > 0) {
            cmdSeekAbsolute(seekBar.progress / 1000.0 * currentDurSec)
          }
          if (!paused) scheduleAutoHide()
        }
      }
    )

    findViewById<View>(R.id.player_root).setOnTouchListener { _, event -> handleTouch(event) }

    initMpv()
    cleanupCacheCopies()
    handleIntent(intent, initial = true)
    showControls(autoHide = false)
    hideSystemBars()
  }

  override fun onNewIntent(intent: Intent) {
    super.onNewIntent(intent)
    setIntent(intent)
    handleIntent(intent, initial = false)
  }

  override fun onPause() {
    saveResume()
    if (mpvCreated && !paused) {
      autoPausedByLifecycle = true
      setPaused(true)
    }
    super.onPause()
  }

  override fun onResume() {
    super.onResume()
    if (::settings.isInitialized) rebuildLadder()
    if (!controlsVisible) hideSystemBars()
    if (autoPausedByLifecycle && mpvCreated) {
      autoPausedByLifecycle = false
      setPaused(false)
    }
  }

  override fun onDestroy() {
    saveResume()
    handler.removeCallbacksAndMessages(null)
    subtitleDialog?.dismiss()
    errorDialog?.dismiss()
    if (mpvCreated) {
      try {
        MPVLib.destroy()
      } catch (e: Exception) {
        // Native side already torn down.
      }
      mpvCreated = false
    }
    super.onDestroy()
  }

  // region mpv lifecycle

  private fun initMpv() {
    try {
      MPVLib.create(applicationContext)
      // Battery-first profile, mirroring mpvRx's proven setup. gpu-context=android
      // is required for the OpenGL vo to init reliably on this device class.
      // HW decode first with SW fallback (10-bit HEVC/H264, AV1), small cache,
      // keyframe seeks, framedrop instead of heat, no shaders/HDR/Vulkan.
      val initial = ladder[ladderIndex]
      MPVLib.setOptionString("vo", initial.vo)
      MPVLib.setOptionString("gpu-api", initial.gpuApi)
      MPVLib.setOptionString("gpu-context", initial.gpuContext)
      MPVLib.setOptionString("hwdec", initial.hwdec)
      MPVLib.setOptionString("framedrop", "vo")
      MPVLib.setOptionString("cache", "yes")
      MPVLib.setOptionString("demuxer-max-bytes", "33554432")
      MPVLib.setOptionString("demuxer-max-back-bytes", "16777216")
      MPVLib.setOptionString("hr-seek", "no")
      MPVLib.setOptionString("keep-open", "yes")
      MPVLib.setOptionString("idle", "yes")
      MPVLib.setOptionString("resume-playback", "no")
      MPVLib.init()
      MPVLib.addObserver(observer)
      MPVLib.observeProperty("pause", MPVLib.MpvFormat.MPV_FORMAT_FLAG)
      MPVLib.observeProperty("eof-reached", MPVLib.MpvFormat.MPV_FORMAT_FLAG)
      MPVLib.observeProperty("time-pos", MPVLib.MpvFormat.MPV_FORMAT_DOUBLE)
      MPVLib.observeProperty("duration", MPVLib.MpvFormat.MPV_FORMAT_DOUBLE)
      MPVLib.observeProperty("video-params", MPVLib.MpvFormat.MPV_FORMAT_NODE)
      mpvCreated = true
      surfaceView.holder.addCallback(surfaceCallback)
      if (surfaceView.holder.surface?.isValid == true) attachSurface(surfaceView.holder)
    } catch (e: Throwable) {
      Log.e("SmoothPlay", "mpv init failed", e)
      mpvCreated = false
      showPlaybackError("The player engine failed to start (${e.javaClass.simpleName})")
    }
  }

  private fun attachSurface(holder: SurfaceHolder) {
    try {
      MPVLib.attachSurface(holder.surface)
      surfaceReady = true
    } catch (e: Exception) {
      // Surface may be mid-teardown; surfaceChanged will retry on next layout.
    }
  }

  private fun onMpvEvent(eventId: Int, data: MPVNode?) {
    when (eventId) {
      MPVLib.MpvEvent.MPV_EVENT_START_FILE ->
        runOnUiThread {
          pendingLoad = true
          fileLoaded = false
        }
      MPVLib.MpvEvent.MPV_EVENT_FILE_LOADED ->
        runOnUiThread {
          fileLoaded = true
          pendingLoad = false
          consecutiveFailures = 0
          eofAdvanceHandled = false
          handler.removeCallbacks(loadWatchdogRunnable)
          if (isAudioOnlyCurrent()) {
            loadHealthy = true
          } else {
            handler.postDelayed(videoWatchdogRunnable, 5000L)
          }
          if (resumePosSec > 2f) cmdSeekAbsolute(resumePosSec.toDouble())
          setPaused(false)
          hideFeedback()
        }
      MPVLib.MpvEvent.MPV_EVENT_END_FILE -> {
        val reason = endFileReason(data)
        runOnUiThread {
          // 0 = finished naturally, 2 = error. Anything else is our own stop/loadfile.
          when (reason) {
            0 ->
              if (settings.autoNext && index + 1 < playlistSize()) {
                playIndex(index + 1, fromEndOfFile = true)
              } else {
                setPaused(true)
                showControls(autoHide = false)
              }
            2 -> {
              if (!loadHealthy) {
                // Failed under the current output settings: retry the same file
                // with the next method before giving up on it.
                failCurrentLoad("This file failed to load")
              } else {
                consecutiveFailures++
                if (consecutiveFailures < 3 && index + 1 < playlistSize()) {
                  playIndex(index + 1, fromEndOfFile = true)
                } else {
                  showFeedback("Can't play this file")
                  showControls(autoHide = false)
                }
              }
            }
          }
        }
      }
    }
  }

  private fun endFileReason(data: MPVNode?): Int {
    if (data == null) return -1
    return try {
      val node = data["reason"]
      node?.asInt()?.toInt() ?: node?.asString()?.toIntOrNull() ?: -1
    } catch (e: Exception) {
      -1
    }
  }

  // endregion

  // region playlist / loading

  private fun playlistSize(): Int = ids?.size ?: urls.size

  private fun handleIntent(intent: Intent?, initial: Boolean) {
    if (intent == null) return
    if (mpvCreated && currentKey.isNotBlank()) saveResume()
    ids = null
    urls.clear()
    index = 0

    val idArray = intent.getLongArrayExtra(EXTRA_IDS)
    if (idArray != null && idArray.isNotEmpty()) {
      ids = idArray
      index = intent.getIntExtra(EXTRA_INDEX, 0).coerceIn(0, idArray.size - 1)
      loadCurrent()
      return
    }

    when (intent.action) {
      Intent.ACTION_SEND -> {
        val text = intent.getStringExtra(Intent.EXTRA_TEXT).orEmpty()
        val url = extractHttpUrl(text)
        if (url != null) openUrl(url) else showFeedback("No link found in that text")
      }
      else -> {
        val data = intent.data
        if (data != null) openUri(data) else if (!initial) showFeedback("Nothing to play")
      }
    }
  }

  private fun openUri(uri: Uri) {
    val scheme = uri.scheme?.lowercase()
    if (scheme == "http" || scheme == "https") {
      openUrl(uri.toString())
    } else {
      urls.add(uri.toString())
      index = 0
      loadCurrent()
    }
  }

  private fun openUrl(url: String) {
    if (PlaylistUtil.isPlaylistUrl(url)) {
      showFeedback("Loading playlist…")
      Thread {
        val text = PlaylistUtil.fetch(url)
        val list = if (text != null) PlaylistUtil.parseM3u(text, url) else emptyList()
        runOnUiThread {
          if (list.isEmpty()) {
            showFeedback("Playlist is empty or unreachable")
            showControls(autoHide = false)
          } else {
            urls.clear()
            urls.addAll(list)
            index = 0
            loadCurrent()
          }
        }
      }.start()
    } else {
      urls.clear()
      urls.add(url)
      index = 0
      loadCurrent()
    }
  }

  private fun playIndex(newIndex: Int, fromEndOfFile: Boolean = false) {
    if (newIndex !in 0 until playlistSize()) return
    if (!fromEndOfFile) saveResume()
    index = newIndex
    loadCurrent()
  }

  private fun loadCurrent() {
    fileLoaded = false
    pendingLoad = false
    eofAdvanceHandled = false
    currentPosSec = 0.0
    currentDurSec = 0.0
    lastSeekCommanded = -1.0
    currentZoom = 0.0
    try {
      safeCommand("set", "video-zoom", "0")
    } catch (e: Exception) {
      // mpv may not be created yet on the very first load.
    }
    timeDur.text = "0:00"
    updateSeekUi()

    val idArray = ids
    if (idArray != null) {
      val id = idArray.getOrNull(index)
      if (id == null) return
      currentKey = "id:$id"
      currentName = queryDisplayName(id) ?: "Video $id"
      resumePosSec = if (settings.resumeEnabled) resume.load(currentKey) else 0f
      titleText.text = currentName
      Thread {
        val path = MediaQuery.resolvePath(contentResolver, id)
        val playable =
          if (path != null && isReadableFile(path)) {
            path
          } else {
            copyContentToCache(uriForId(id))
          }
        runOnUiThread {
          if (playable != null) loadfileIntoMpv(playable) else onLoadFailed()
        }
      }.start()
      return
    }

    val url = urls.getOrNull(index) ?: return
    currentKey = url
    currentName = displayNameForUrl(url)
    resumePosSec = if (settings.resumeEnabled) resume.load(url) else 0f
    titleText.text = currentName
    if (url.startsWith("content://")) {
      Thread {
        val playable = copyContentToCache(Uri.parse(url))
        runOnUiThread {
          if (playable != null) loadfileIntoMpv(playable) else onLoadFailed()
        }
      }.start()
    } else {
      loadfileIntoMpv(url)
    }
  }

  private fun loadfileIntoMpv(playable: String) {
    if (isFinishing || isDestroyed || !mpvCreated) return
    currentPlayable = playable
    if (safeCommand("loadfile", playable, "replace")) {
      pendingLoad = true
      fileLoaded = false
      videoParamsSeen = false
      loadHealthy = false
      handler.removeCallbacks(loadWatchdogRunnable)
      handler.removeCallbacks(videoWatchdogRunnable)
      val timeoutMs = if (playable.startsWith("http")) 20_000L else 9_000L
      handler.postDelayed(loadWatchdogRunnable, timeoutMs)
    } else {
      failCurrentLoad("The player engine rejected this file")
    }
  }

  private fun rebuildLadder() {
    ladder = PlaybackLadder.ladderFor(settings.videoOutput, settings.decoder)
    ladderIndex = ladderIndex.coerceIn(0, ladder.size - 1)
  }

  private fun applyOutputConfig(config: OutputConfig) {
    safeCommand("set", "vo", config.vo)
    safeCommand("set", "gpu-api", config.gpuApi)
    safeCommand("set", "gpu-context", config.gpuContext)
    safeCommand("set", "hwdec", config.hwdec)
  }

  private fun failCurrentLoad(reason: String) {
    if (ladderIndex < ladder.size - 1) {
      ladderIndex++
      val config = ladder[ladderIndex]
      applyOutputConfig(config)
      showFeedback("Retrying with ${config.label}")
      val playable = currentPlayable
      if (playable != null) {
        loadfileIntoMpv(playable)
      } else {
        showPlaybackError(reason)
      }
    } else {
      showPlaybackError(reason)
    }
  }

  private fun isAudioOnlyCurrent(): Boolean {
    val ext = currentName.lowercase().substringAfterLast('.', "")
    return ext in audioExtensions
  }

  private fun isReadableFile(path: String): Boolean =
    try {
      FileInputStream(File(path)).close()
      true
    } catch (e: Throwable) {
      false
    }

  private fun showPlaybackError(reason: String) {
    if (isFinishing || isDestroyed) return
    val tried = ladder.take(ladderIndex + 1).joinToString("\n• ") { it.label }
    val source =
      currentPlayable?.let { if (it.startsWith("http")) "streaming link" else "local file" }
        ?: "unknown source"
    val message = buildString {
      append("\u201C").append(currentName.ifBlank { "This video" }).append("\u201D won't play.\n\n")
      append("Reason: ").append(reason).append("\n")
      append("Source: ").append(source).append("\n\n")
      append("Video methods tried:\n• ").append(tried)
    }
    errorDialog?.dismiss()
    val dialog =
      AlertDialog.Builder(this)
        .setTitle("Couldn't play this video")
        .setMessage(message)
        .setPositiveButton("Copy debug info") { _, _ -> copyDebugInfo(reason) }
        .setNeutralButton("Close", null)
        .create()
    errorDialog = dialog
    // Deferred: this can fire during onCreate, before the window is attached,
    // where .show() would throw BadTokenException and crash the player open.
    window.decorView.post {
      if (!isFinishing && !isDestroyed) {
        try {
          dialog.show()
        } catch (e: Throwable) {
          // Window not ready; the feedback text still tells the story.
        }
      }
    }
    showControls(autoHide = false)
  }

  private fun copyDebugInfo(reason: String) {
    val info = buildString {
      append("SmoothPlay debug\n")
      append("file: ").append(currentName).append("\n")
      append("source: ").append(currentPlayable ?: "?").append("\n")
      append("reason: ").append(reason).append("\n")
      append("output tried: ").append(ladder.getOrNull(ladderIndex)?.label ?: "?").append("\n")
      append("output setting: ").append(settings.videoOutput.name).append("\n")
      append("decoder setting: ").append(settings.decoder.name).append("\n")
      append("device: ").append(android.os.Build.MANUFACTURER).append(" ")
      append(android.os.Build.MODEL)
      append(" (Android ").append(android.os.Build.VERSION.RELEASE)
      append(", API ").append(android.os.Build.VERSION.SDK_INT).append(")\n")
    }
    val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText("SmoothPlay debug", info))
    Toast.makeText(this, "Debug info copied — paste it back to your developer", Toast.LENGTH_SHORT)
      .show()
  }

  private fun onLoadFailed() {
    showPlaybackError("Couldn't open the file. Storage permission may be missing.")
  }

  private fun copyContentToCache(uri: Uri): String? =
    try {
      val mime = contentResolver.getType(uri)
      val ext =
        mime?.let { MimeTypeMap.getSingleton().getExtensionFromMimeType(it) }?.takeIf { it.isNotBlank() }
          ?: "mp4"
      val file = File(cacheDir, "incoming_${System.currentTimeMillis()}.$ext")
      val input = contentResolver.openInputStream(uri) ?: return null
      input.use { file.outputStream().use { out -> it.copyTo(out) } }
      file.absolutePath
    } catch (e: Exception) {
      null
    }

  private fun cleanupCacheCopies() {
    Thread {
      try {
        val cutoff = System.currentTimeMillis() - 24L * 60L * 60L * 1000L
        cacheDir.listFiles()?.forEach { f ->
          if (f.name.startsWith("incoming_") && f.lastModified() < cutoff) f.delete()
        }
      } catch (e: Exception) {
        // Best-effort tidy only.
      }
    }.start()
  }

  private fun uriForId(id: Long): Uri =
    ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, id)

  private fun queryDisplayName(id: Long): String? =
    try {
      contentResolver.query(
        uriForId(id),
        arrayOf(MediaStore.MediaColumns.DISPLAY_NAME),
        null,
        null,
        null,
      )?.use { c -> if (c.moveToFirst()) c.getString(0) else null }
    } catch (e: Exception) {
      null
    }

  private fun displayNameForUrl(url: String): String {
    val segment = url.substringBefore('?').substringAfterLast('/')
    if (segment.isBlank()) return url
    return try {
      URLDecoder.decode(segment, "UTF-8")
    } catch (e: Exception) {
      segment
    }
  }

  private fun extractHttpUrl(text: String): String? {
    val match = Regex("""https?://[^\s"'<>]+""").find(text) ?: return null
    return match.value.trimEnd('.', ',', ';', ')', ']', '}', '"', '\'')
  }

  // endregion

  // region transport

  private fun onPrevPressed() {
    showControls(autoHide = true)
    if (currentPosSec > 5.0) {
      cmdSeekAbsolute(0.0)
    } else if (index > 0) {
      playIndex(index - 1)
    } else {
      cmdSeekAbsolute(0.0)
    }
  }

  private fun onNextPressed() {
    showControls(autoHide = true)
    if (index + 1 < playlistSize()) {
      playIndex(index + 1)
    } else {
      showFeedback("Last video")
    }
  }

  private fun togglePlay() = setPaused(!paused)

  private fun setPaused(value: Boolean) {
    paused = value
    syncPlayButton()
    if (mpvCreated) {
      try {
        safeCommand("set", "pause", if (value) "yes" else "no")
      } catch (e: Exception) {
        // mpv busy; the pause property observer will reconcile the button.
      }
    }
    if (value) showControls(autoHide = false) else scheduleAutoHide()
  }

  private fun syncPlayButton() {
    btnPlay.text = if (paused) "Play" else "Pause"
  }

  private fun safeCommand(vararg args: String): Boolean =
    try {
      MPVLib.command(*args)
      true
    } catch (e: Throwable) {
      false
    }

  private fun cmdSeekAbsolute(seconds: Double) {
    if (!mpvCreated || seconds < 0) return
    try {
      safeCommand("seek", String.format(Locale.US, "%.3f", seconds), "absolute")
    } catch (e: Exception) {
      // Seeking before load is dropped by mpv; FILE_LOADED applies resume.
    }
  }

  private fun seekRelative(seconds: Double) {
    if (!mpvCreated || !fileLoaded) return
    try {
      safeCommand("seek", String.format(Locale.US, "%.3f", seconds), "relative")
    } catch (e: Exception) {
      return
    }
    val shown = seconds.roundToInt()
    showFeedback(if (shown >= 0) "+${shown}s" else "${shown}s")
  }

  private fun updateSeekUi() {
    if (currentDurSec > 0) {
      seekBar.progress = (currentPosSec / currentDurSec * 1000).toInt().coerceIn(0, 1000)
      timeCur.text = Fmt.durationSec(currentPosSec)
    } else {
      seekBar.progress = 0
      timeCur.text = "0:00"
    }
  }

  private fun saveResume() {
    if (currentKey.isBlank() || !::resume.isInitialized) return
    if (::settings.isInitialized && !settings.resumeEnabled) {
      resume.clear(currentKey)
      return
    }
    val pos = currentPosSec
    val dur = currentDurSec
    if (pos > 3.0 && (dur <= 0 || dur - pos > 8.0)) {
      resume.save(currentKey, pos.toFloat())
    } else {
      resume.clear(currentKey)
    }
  }

  // endregion

  // region controls + feedback

  private fun showControls(autoHide: Boolean) {
    controlsVisible = true
    topBar.visibility = View.VISIBLE
    bottomBar.visibility = View.VISIBLE
    try {
      windowController.show(WindowInsetsCompat.Type.systemBars())
    } catch (e: Exception) {
      // Decor view not ready yet.
    }
    if (autoHide && !paused) scheduleAutoHide() else handler.removeCallbacks(hideControlsRunnable)
  }

  private fun hideControls() {
    controlsVisible = false
    topBar.visibility = View.GONE
    bottomBar.visibility = View.GONE
    hideSystemBars()
  }

  private fun hideSystemBars() {
    try {
      windowController.hide(WindowInsetsCompat.Type.systemBars())
    } catch (e: Exception) {
      // Decor view not ready yet.
    }
  }

  private fun scheduleAutoHide() {
    handler.removeCallbacks(hideControlsRunnable)
    handler.postDelayed(hideControlsRunnable, 3500L)
  }

  private fun toggleControls() {
    if (controlsVisible) hideControls() else showControls(autoHide = true)
  }

  private fun showFeedback(text: String, millis: Long = 1300L) {
    centerFeedback.text = text
    centerFeedback.visibility = View.VISIBLE
    handler.removeCallbacks(hideFeedbackRunnable)
    handler.postDelayed(hideFeedbackRunnable, millis)
  }

  private fun hideFeedback() {
    handler.removeCallbacks(hideFeedbackRunnable)
    centerFeedback.visibility = View.GONE
  }

  // endregion

  // region gestures

  private fun rootWidth(): Float =
    surfaceView.width.takeIf { it > 0 }?.toFloat() ?: resources.displayMetrics.widthPixels.toFloat()

  private fun rootHeight(): Float =
    surfaceView.height.takeIf { it > 0 }?.toFloat() ?: resources.displayMetrics.heightPixels.toFloat()

  private fun handleTouch(event: MotionEvent): Boolean {
    scaleDetector.onTouchEvent(event)
    when (event.actionMasked) {
      MotionEvent.ACTION_DOWN -> {
        handler.removeCallbacks(singleTapRunnable)
        handler.removeCallbacks(longPressRunnable)
        holdSeekDir = 0
        handler.removeCallbacks(holdTickRunnable)
        downX = event.x
        downY = event.y
        downTime = SystemClock.uptimeMillis()
        gestureMode = GestureMode.NONE
        lastSeekCommanded = -1.0
        handler.postDelayed(longPressRunnable, 550L)
        return true
      }
      MotionEvent.ACTION_MOVE -> {
        if (scaleDetector.isInProgress) {
          cancelGesture()
          return true
        }
        val dx = event.x - downX
        val dy = event.y - downY
        if (gestureMode == GestureMode.NONE && holdSeekDir == 0) {
          if (maxOf(abs(dx), abs(dy)) > touchSlopPx) {
            handler.removeCallbacks(longPressRunnable)
            lastTapTime = 0L
            gestureMode =
              when {
                abs(dx) >= abs(dy) -> GestureMode.SEEK
                downX < rootWidth() / 2f -> GestureMode.BRIGHTNESS
                else -> GestureMode.VOLUME
              }
            gestureStartPos = currentPosSec
            gestureStartVolume =
              audioManager?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: 0
            gestureStartBrightness = currentBrightness()
          }
        }
        when (gestureMode) {
          GestureMode.SEEK -> applySeekGesture(dx)
          GestureMode.VOLUME -> applyVolumeGesture(dy)
          GestureMode.BRIGHTNESS -> applyBrightnessGesture(dy)
          GestureMode.NONE -> {}
        }
        return true
      }
      MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
        val wasTap =
          gestureMode == GestureMode.NONE &&
            holdSeekDir == 0 &&
            SystemClock.uptimeMillis() - downTime < 400L
        handler.removeCallbacks(longPressRunnable)
        val wasSeek = gestureMode == GestureMode.SEEK
        holdSeekDir = 0
        handler.removeCallbacks(holdTickRunnable)
        gestureMode = GestureMode.NONE
        if (wasSeek && fileLoaded) cmdSeekAbsolute(currentPosSec)
        if (wasTap && event.actionMasked == MotionEvent.ACTION_UP) onTapUp(event.x)
        return true
      }
      else -> return false
    }
  }

  private fun cancelGesture() {
    gestureMode = GestureMode.NONE
    holdSeekDir = 0
    handler.removeCallbacks(longPressRunnable)
    handler.removeCallbacks(holdTickRunnable)
  }

  private fun onTapUp(x: Float) {
    val now = SystemClock.uptimeMillis()
    val width = rootWidth()
    val isDouble = now - lastTapTime < 320L && abs(x - lastTapX) < width * 0.2f
    if (isDouble) {
      handler.removeCallbacks(singleTapRunnable)
      lastTapTime = 0L
      when {
        x < width / 3f -> seekRelative(-settings.seekStepSeconds.toDouble())
        x > width * 2f / 3f -> seekRelative(settings.seekStepSeconds.toDouble())
        else -> togglePlay()
      }
    } else {
      lastTapTime = now
      lastTapX = x
      handler.removeCallbacks(singleTapRunnable)
      handler.postDelayed(singleTapRunnable, 300L)
    }
  }

  private fun applySeekGesture(dx: Float) {
    if (!fileLoaded || currentDurSec <= 0) return
    val range = maxOf(currentDurSec * 0.5, 30.0)
    val target = (gestureStartPos + dx / rootWidth() * range).coerceIn(0.0, currentDurSec)
    if (abs(target - lastSeekCommanded) >= 1.0) {
      cmdSeekAbsolute(target)
      lastSeekCommanded = target
    }
    currentPosSec = target
    updateSeekUi()
    showFeedback("${Fmt.durationSec(target)} / ${Fmt.durationSec(currentDurSec)}")
  }

  private fun applyVolumeGesture(dy: Float) {
    val manager = audioManager ?: return
    val maxVolume = manager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
    if (maxVolume <= 0) return
    val volume =
      (gestureStartVolume + (-dy / rootHeight()) * maxVolume).roundToInt().coerceIn(0, maxVolume)
    manager.setStreamVolume(AudioManager.STREAM_MUSIC, volume, 0)
    showFeedback("Volume ${(volume * 100 / maxVolume)}%")
  }

  private fun applyBrightnessGesture(dy: Float) {
    val brightness = (gestureStartBrightness + (-dy / rootHeight())).coerceIn(0.05f, 1f)
    val params = window.attributes
    params.screenBrightness = brightness
    window.attributes = params
    showFeedback("Brightness ${(brightness * 100).roundToInt()}%")
  }

  private fun currentBrightness(): Float {
    val windowBrightness = window.attributes.screenBrightness
    if (windowBrightness >= 0f) return windowBrightness
    return try {
      Settings.System.getInt(contentResolver, Settings.System.SCREEN_BRIGHTNESS) / 255f
    } catch (e: Exception) {
      0.5f
    }
  }

  // endregion

  // region subtitles (Wyzie)

  private fun showSubtitleDialog() {
    if (!mpvCreated || !fileLoaded) {
      showFeedback("Nothing playing yet")
      return
    }
    val view = LayoutInflater.from(this).inflate(R.layout.dialog_subtitles, null)
    val listView = view.findViewById<ListView>(R.id.sub_list)
    val status = view.findViewById<TextView>(R.id.sub_status)
    val queryEdit = view.findViewById<EditText>(R.id.sub_query)
    val progress = view.findViewById<ProgressBar>(R.id.sub_progress)
    val searchButton = view.findViewById<Button>(R.id.sub_search)

    val parsed = TitleCleaner.parse(currentName)
    queryEdit.setText(parsed.title)

    var results: List<WyzieSubtitle> = emptyList()
    val adapter =
      object : ArrayAdapter<WyzieSubtitle>(this, R.layout.item_subtitle, mutableListOf()) {
        override fun getView(position: Int, convertView: View?, parent: android.view.ViewGroup): View {
          val textView =
            (convertView as? TextView)
              ?: LayoutInflater.from(parent.context).inflate(
                  R.layout.item_subtitle,
                  parent,
                  false,
                ) as TextView
          textView.text = getItem(position)?.display.orEmpty()
          return textView
        }
      }
    listView.adapter = adapter
    status.text =
      if (parsed.season != null && parsed.episode != null) {
        "S${parsed.season}E${parsed.episode} detected — search to find subtitles"
      } else {
        "Search Wyzie for \"${parsed.title}\""
      }

    fun doSearch() {
      val query = queryEdit.text?.toString()?.trim().orEmpty()
      if (query.isBlank()) {
        status.text = "Type a title first"
        return
      }
      searchButton.isEnabled = false
      progress.visibility = View.VISIBLE
      status.text = "Searching Wyzie…"
      Thread {
        val language = settings.subtitleLanguage
        var found =
          if (language.isBlank()) {
            WyzieSearch.search(query, parsed.season, parsed.episode, "")
          } else {
            WyzieSearch.search(query, parsed.season, parsed.episode, language)
          }
        if (found.isEmpty() && language.isNotBlank()) {
          found = WyzieSearch.search(query, parsed.season, parsed.episode, "")
        }
        val finalResults = found
        runOnUiThread {
          if (isFinishing || isDestroyed) return@runOnUiThread
          searchButton.isEnabled = true
          progress.visibility = View.GONE
          results = finalResults
          adapter.clear()
          adapter.addAll(finalResults)
          adapter.notifyDataSetChanged()
          status.text =
            if (finalResults.isEmpty()) {
              "No subtitles found for \"$query\""
            } else {
              "${finalResults.size} subtitles — tap one to load it"
            }
        }
      }.start()
    }

    searchButton.setOnClickListener { doSearch() }
    queryEdit.setOnEditorActionListener { _, actionId, _ ->
      if (actionId == EditorInfo.IME_ACTION_SEARCH) {
        doSearch()
        true
      } else {
        false
      }
    }

    val dialog = AlertDialog.Builder(this).setView(view).create()
    subtitleDialog = dialog
    listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
      val subtitle = results.getOrNull(position) ?: return@OnItemClickListener
      try {
        safeCommand("sub-add", subtitle.url, "select")
        showFeedback("Subtitle loaded")
        dialog.dismiss()
      } catch (e: Exception) {
        status.text = "Couldn't load that subtitle"
      }
    }
    dialog.show()
    // Search right away with the cleaned-up title so results are ready.
    if (queryEdit.text?.isNotBlank() == true) doSearch()
  }

  // endregion

  companion object {
    private const val EXTRA_IDS = "ids"
    private const val EXTRA_INDEX = "index"

    fun playVideoIntent(context: Context, firstUri: Uri, ids: List<Long>, index: Int): Intent =
      Intent(context, PlayerActivity::class.java).apply {
        putExtra(EXTRA_IDS, ids.toLongArray())
        putExtra(EXTRA_INDEX, index)
        data = firstUri
      }
  }

}

package app.smoothplay

/** Which video output the user prefers. AUTO walks the full fallback ladder. */
enum class VideoOutputSetting(val label: String) {
  AUTO("Auto (recommended)"),
  OPENGL("OpenGL"),
  MEDIACODEC("MediaCodec surface");

  companion object {
    fun fromName(name: String?): VideoOutputSetting =
      entries.firstOrNull { it.name == name } ?: AUTO
  }
}

/** Decoder preference. AUTO = hardware first, software fallback for 10-bit/AV1. */
enum class DecoderSetting(val label: String) {
  AUTO("Hardware, with software fallback"),
  SOFTWARE_ONLY("Software only");

  companion object {
    fun fromName(name: String?): DecoderSetting =
      entries.firstOrNull { it.name == name } ?: AUTO
  }
}

/** One concrete mpv output configuration. */
data class OutputConfig(
  val vo: String,
  val gpuApi: String,
  val gpuContext: String,
  val hwdec: String,
  val label: String,
)

/**
 * Ordered fallback ladder of output configurations. The player tries the first
 * rung and, if a file fails to produce video (bad GPU context, decoder limits),
 * retries the same file with the next rung instead of giving up. gpu-context
 * "android" mirrors mpvRx's proven setup for this device class.
 */
object PlaybackLadder {
  val OPENGL_HW =
    OutputConfig(
      vo = "gpu",
      gpuApi = "opengl",
      gpuContext = "android",
      hwdec = "mediacodec,mediacodec-copy,no",
      label = "OpenGL + hardware decode",
    )
  val EMBED_HW =
    OutputConfig(
      vo = "mediacodec_embedded",
      gpuApi = "opengl",
      gpuContext = "android",
      hwdec = "mediacodec",
      label = "MediaCodec surface + hardware decode",
    )
  val OPENGL_SW =
    OutputConfig(
      vo = "gpu",
      gpuApi = "opengl",
      gpuContext = "android",
      hwdec = "no",
      label = "OpenGL + software decode",
    )

  fun ladderFor(output: VideoOutputSetting, decoder: DecoderSetting): List<OutputConfig> {
    if (decoder == DecoderSetting.SOFTWARE_ONLY) return listOf(OPENGL_SW)
    return when (output) {
      VideoOutputSetting.AUTO -> listOf(OPENGL_HW, EMBED_HW, OPENGL_SW)
      VideoOutputSetting.OPENGL -> listOf(OPENGL_HW, OPENGL_SW)
      VideoOutputSetting.MEDIACODEC -> listOf(EMBED_HW, OPENGL_HW, OPENGL_SW)
    }
  }
}

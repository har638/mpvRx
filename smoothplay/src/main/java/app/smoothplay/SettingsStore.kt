package app.smoothplay

import android.content.Context

/** Tiny SharedPreferences-backed settings. Defaults are the battery-first profile. */
class SettingsStore(context: Context) {
  private val prefs = context.getSharedPreferences("smoothplay_settings", Context.MODE_PRIVATE)

  var resumeEnabled: Boolean
    get() = prefs.getBoolean(KEY_RESUME, true)
    set(value) {
      prefs.edit().putBoolean(KEY_RESUME, value).apply()
    }

  var autoNext: Boolean
    get() = prefs.getBoolean(KEY_AUTO_NEXT, true)
    set(value) {
      prefs.edit().putBoolean(KEY_AUTO_NEXT, value).apply()
    }

  var keepScreenOn: Boolean
    get() = prefs.getBoolean(KEY_KEEP_SCREEN_ON, true)
    set(value) {
      prefs.edit().putBoolean(KEY_KEEP_SCREEN_ON, value).apply()
    }

  var videoOutput: VideoOutputSetting
    get() = VideoOutputSetting.fromName(prefs.getString(KEY_VIDEO_OUTPUT, null))
    set(value) {
      prefs.edit().putString(KEY_VIDEO_OUTPUT, value.name).apply()
    }

  var decoder: DecoderSetting
    get() = DecoderSetting.fromName(prefs.getString(KEY_DECODER, null))
    set(value) {
      prefs.edit().putString(KEY_DECODER, value.name).apply()
    }

  var seekStepSeconds: Int
    get() = prefs.getInt(KEY_SEEK_STEP, 10)
    set(value) {
      prefs.edit().putInt(KEY_SEEK_STEP, value).apply()
    }

  /** Wyzie language code ("en", "ur", ...) or "" for all languages. */
  var subtitleLanguage: String
    get() = prefs.getString(KEY_SUBTITLE_LANGUAGE, "en") ?: "en"
    set(value) {
      prefs.edit().putString(KEY_SUBTITLE_LANGUAGE, value).apply()
    }

  private companion object {
    const val KEY_RESUME = "resume_enabled"
    const val KEY_AUTO_NEXT = "auto_next"
    const val KEY_KEEP_SCREEN_ON = "keep_screen_on"
    const val KEY_VIDEO_OUTPUT = "video_output"
    const val KEY_DECODER = "decoder"
    const val KEY_SEEK_STEP = "seek_step"
    const val KEY_SUBTITLE_LANGUAGE = "subtitle_language"
  }
}

/** Languages offered for Wyzie subtitle search. */
object SubtitleLanguages {
  data class Choice(val label: String, val code: String)

  val choices: List<Choice> =
    listOf(
      Choice("English", "en"),
      Choice("Urdu", "ur"),
      Choice("Hindi", "hi"),
      Choice("Spanish", "es"),
      Choice("All languages", ""),
    )

  fun labelFor(code: String): String =
    choices.firstOrNull { it.code == code }?.label ?: code.ifBlank { "All languages" }
}

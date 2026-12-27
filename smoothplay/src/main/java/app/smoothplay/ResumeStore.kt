package app.smoothplay

import android.content.Context

/** Per-file resume positions in a tiny SharedPreferences store. */
class ResumeStore(context: Context) {
  private val prefs = context.getSharedPreferences("resume", Context.MODE_PRIVATE)

  fun save(key: String, positionSec: Float) {
    if (key.isBlank()) return
    if (positionSec <= 0f) {
      prefs.edit().remove(key).apply()
    } else {
      prefs.edit().putFloat(key, positionSec).apply()
    }
  }

  fun load(key: String): Float = if (key.isBlank()) 0f else prefs.getFloat(key, 0f)

  fun clear(key: String) {
    if (key.isNotBlank()) prefs.edit().remove(key).apply()
  }
}

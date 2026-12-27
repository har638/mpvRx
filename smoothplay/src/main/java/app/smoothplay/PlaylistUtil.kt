package app.smoothplay

import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

/** Minimal .m3u/.m3u8 handling for shared https playlists. Pure parsing is unit-tested. */
object PlaylistUtil {
  fun isPlaylistUrl(url: String): Boolean {
    val path = url.substringBefore('?').trim().lowercase()
    return path.endsWith(".m3u") || path.endsWith(".m3u8")
  }

  fun parseM3u(text: String, baseUrl: String): List<String> {
    val out = ArrayList<String>()
    for (rawLine in text.lineSequence()) {
      val line = rawLine.trim()
      if (line.isEmpty() || line.startsWith('#')) continue
      val resolved =
        when {
          line.startsWith("http://", ignoreCase = true) ||
            line.startsWith("https://", ignoreCase = true) ||
            line.startsWith("file:", ignoreCase = true) -> line
          else ->
            try {
              URL(URL(baseUrl), line).toString()
            } catch (e: Exception) {
              line
            }
        }
      out.add(resolved)
    }
    return out
  }

  /** Blocking fetch; call from a background thread. Returns null on any failure. */
  fun fetch(urlString: String): String? {
    var conn: HttpURLConnection? = null
    return try {
      conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
        connectTimeout = 15_000
        readTimeout = 15_000
        instanceFollowRedirects = true
        setRequestProperty("User-Agent", "SmoothPlay/1.0")
      }
      if (conn.responseCode !in 200..299) {
        null
      } else {
        BufferedReader(InputStreamReader(conn.inputStream, Charsets.UTF_8)).use { it.readText() }
      }
    } catch (e: Exception) {
      null
    } finally {
      conn?.disconnect()
    }
  }
}

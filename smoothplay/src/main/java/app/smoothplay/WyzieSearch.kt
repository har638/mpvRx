package app.smoothplay

import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/** One subtitle hit from Wyzie. */
data class WyzieSubtitle(
  val url: String,
  val language: String,
  val display: String,
  val fileName: String,
  val isHearingImpaired: Boolean,
)

/**
 * Very small client for the Wyzie subtitle search API (https://wyzie.io):
 * GET /search?id=<title>&season=&episode=&language=<codes>&unzip=true
 * No account needed. Blocking calls — use a background thread.
 */
object WyzieSearch {
  private const val BASE = "https://sub.wyzie.io/search"

  fun search(queryTitle: String, season: Int?, episode: Int?, languageCodes: String): List<WyzieSubtitle> {
    val params = buildList {
      add("id=${enc(queryTitle)}")
      if (season != null) add("season=$season")
      if (episode != null) add("episode=$episode")
      add("language=${enc(languageCodes)}")
      add("source=all")
      add("unzip=true")
    }
    val urlString = params.joinToString("&", prefix = "$BASE?")
    val body = fetchText(urlString) ?: return emptyList()
    return try {
      val arr = JSONArray(body)
      val out = ArrayList<WyzieSubtitle>(arr.length())
      for (i in 0 until arr.length()) {
        val o = arr.optJSONObject(i) ?: continue
        val url = o.optString("url")
        if (url.isBlank()) continue
        val fileName = o.optString("fileName").ifBlank { o.optString("release") }
        val display =
          listOfNotNull(
              o.optString("display").takeIf { it.isNotBlank() },
              o.optString("language").takeIf { it.isNotBlank() },
              fileName.takeIf { it.isNotBlank() },
              if (o.optBoolean("isHearingImpaired")) "[CC]" else null,
            )
            .joinToString(" • ")
        out.add(
          WyzieSubtitle(
            url = url,
            language = o.optString("language"),
            display = display.ifBlank { url },
            fileName = fileName,
            isHearingImpaired = o.optBoolean("isHearingImpaired"),
          )
        )
      }
      out
    } catch (e: Exception) {
      emptyList()
    }
  }

  private fun fetchText(urlString: String): String? {
    var conn: HttpURLConnection? = null
    return try {
      conn = (URL(urlString).openConnection() as HttpURLConnection).apply {
        connectTimeout = 15_000
        readTimeout = 15_000
        instanceFollowRedirects = true
        setRequestProperty("User-Agent", "SmoothPlay/1.0")
      }
      // Wyzie answers 400 "No subtitles found" when nothing matches.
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

  private fun enc(value: String): String = URLEncoder.encode(value, Charsets.UTF_8.name())
}

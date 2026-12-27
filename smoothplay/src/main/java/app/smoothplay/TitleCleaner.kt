package app.smoothplay

/**
 * Turns a messy file name into a subtitle-search query.
 * "My.Movie.2024.1080p.WEBRip.x264.mkv" -> title "My Movie", year 2024.
 * "Show.S01E02.HDTV.mkv" -> title "Show", season 1, episode 2.
 * Pure functions, unit-tested.
 */
object TitleCleaner {
  data class Parsed(
    val title: String,
    val year: Int? = null,
    val season: Int? = null,
    val episode: Int? = null,
  )

  private val episodeRegex = Regex("""(?i)\bS(\d{1,2})E(\d{1,3})\b""")
  private val yearRegex = Regex("""\b(19\d{2}|20\d{2})\b""")
  private val qualityWords =
    setOf(
      "1080p", "720p", "480p", "2160p", "4k", "uhd", "hdrip", "webrip", "web-dl", "webdl",
      "bluray", "bdrip", "hdtv", "x264", "x265", "h264", "h265", "hevc", "avc", "aac", "dts",
      "ac3", "proper", "repack", "extended", "remux", "hdr", "xvid", "divx", "amzn", "nf",
    )

  fun parse(rawName: String): Parsed {
    val withoutExt = if (rawName.contains('.')) rawName.substringBeforeLast('.') else rawName
    val episodeMatch = episodeRegex.find(withoutExt)
    val yearMatch = yearRegex.find(withoutExt)
    val season = episodeMatch?.groupValues?.getOrNull(1)?.toIntOrNull()
    val episode = episodeMatch?.groupValues?.getOrNull(2)?.toIntOrNull()
    val year = yearMatch?.groupValues?.getOrNull(1)?.toIntOrNull()

    val cutAt =
      listOfNotNull(yearMatch?.range?.first, episodeMatch?.range?.first).minOrNull()
    val head = if (cutAt != null) withoutExt.substring(0, cutAt) else withoutExt

    val words =
      head
        .replace(Regex("[._\\-]+"), " ")
        .split(Regex("\\s+"))
        .map { it.trim(' ', '-', '[', ']', '(', ')') }
        .filter { it.isNotEmpty() && it.lowercase() !in qualityWords }
    val title = words.joinToString(" ").trim(' ', '-').ifBlank { withoutExt.replace('_', ' ') }
    return Parsed(title = title, year = year, season = season, episode = episode)
  }
}

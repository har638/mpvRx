package app.smoothplay

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SmoothPlayLogicTest {
  @Test
  fun `movie filename parses title and year`() {
    val parsed = TitleCleaner.parse("My.Movie.2024.1080p.WEBRip.x264.mkv")
    assertEquals("My Movie", parsed.title)
    assertEquals(2024, parsed.year)
    assertNull(parsed.season)
    assertNull(parsed.episode)
  }

  @Test
  fun `episode filename parses season and episode`() {
    val parsed = TitleCleaner.parse("Some.Show.S01E02.HDTV.mkv")
    assertEquals("Some Show", parsed.title)
    assertNull(parsed.year)
    assertEquals(1, parsed.season)
    assertEquals(2, parsed.episode)
  }

  @Test
  fun `plain filename keeps its title`() {
    val parsed = TitleCleaner.parse("Plain Title.mkv")
    assertEquals("Plain Title", parsed.title)
  }

  @Test
  fun `m3u parsing resolves relative entries`() {
    val text = "#EXTM3U\n#EXTINF:0,\nhttps://a.b/c.mp4\nrel/d.mp4\n\n#EXTINF:0,\nhttps://e.f/g.mkv"
    val entries = PlaylistUtil.parseM3u(text, "https://x.y/dir/list.m3u")
    assertEquals(listOf("https://a.b/c.mp4", "https://x.y/dir/rel/d.mp4", "https://e.f/g.mkv"), entries)
  }

  @Test
  fun `playlist url detection`() {
    assertTrue(PlaylistUtil.isPlaylistUrl("https://x.y/a.m3u8?token=1"))
    assertTrue(PlaylistUtil.isPlaylistUrl("http://x.y/A.M3U"))
  }

  @Test
  fun `duration formatting`() {
    assertEquals("1:05", Fmt.durationSec(65.0))
    assertEquals("1:01:01", Fmt.durationSec(3661.0))
    assertEquals("0:00", Fmt.durationSec(0.0))
    assertEquals("0:00", Fmt.durationSec(-5.0))
    assertEquals("0:00", Fmt.durationSec(Double.NaN))
  }

  @Test
  fun `auto ladder starts with OpenGL hardware and ends with software`() {
    val ladder = PlaybackLadder.ladderFor(VideoOutputSetting.AUTO, DecoderSetting.AUTO)
    assertEquals("gpu", ladder.first().vo)
    assertEquals("opengl", ladder.first().gpuApi)
    assertEquals("mediacodec,mediacodec-copy,no", ladder.first().hwdec)
    assertEquals("no", ladder.last().hwdec)
    assertTrue(ladder.any { it.vo == "mediacodec_embedded" })
    assertTrue(ladder.all { it.gpuContext == "android" })
  }

  @Test
  fun `OpenGL setting never uses MediaCodec surface`() {
    val ladder = PlaybackLadder.ladderFor(VideoOutputSetting.OPENGL, DecoderSetting.AUTO)
    assertTrue(ladder.none { it.vo == "mediacodec_embedded" })
    assertEquals("gpu", ladder.first().vo)
  }

  @Test
  fun `MediaCodec setting starts with embedded surface and plain mediacodec`() {
    val ladder = PlaybackLadder.ladderFor(VideoOutputSetting.MEDIACODEC, DecoderSetting.AUTO)
    assertEquals("mediacodec_embedded", ladder.first().vo)
    assertEquals("mediacodec", ladder.first().hwdec)
  }

  @Test
  fun `software only decoder means a single software rung`() {
    val ladder = PlaybackLadder.ladderFor(VideoOutputSetting.AUTO, DecoderSetting.SOFTWARE_ONLY)
    assertEquals(1, ladder.size)
    assertEquals("no", ladder[0].hwdec)
  }

  @Test
  fun `unknown setting names fall back to defaults`() {
    assertEquals(VideoOutputSetting.AUTO, VideoOutputSetting.fromName("bogus"))
    assertEquals(VideoOutputSetting.AUTO, VideoOutputSetting.fromName(null))
    assertEquals(DecoderSetting.AUTO, DecoderSetting.fromName(null))
  }
}

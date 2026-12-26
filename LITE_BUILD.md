# mpvRx Lite build

A battery-first flavor of mpvRx for low-RAM Android 10 handsets — the reference device is
the Infinix Hot 9 Play (X680B): Helio A22, PowerVR GE8320, 3 GB RAM, 720×1600, arm64-v8a.

Lite is the same codebase with its own `applicationId` (`app.gyrolet.mpvrx.lite`), its
own label ("mpvRx Lite") and a forest-green launcher icon + splash, so it installs
**alongside** the standard build and the two are easy to tell apart in the drawer and in
the Open-with chooser. Settings, history, cookies and the mpv core are per-app: lite
starts from its own defaults, with the restrictions below forced on regardless of what is
stored. Everything below is forced at runtime by `LiteMode`
(`app.gyrolet.mpvrx.utils.device.LiteMode`, backed by `BuildConfig.IS_LITE_BUILD`), so
stored preferences from a previous install cannot silently re-enable the expensive paths.

## Build & install

```bash
./gradlew assembleLiteRelease
# arm64-v8a only, automatically. Equivalent explicit form:
./gradlew assembleLiteRelease -PtargetAbi=arm64-v8a
```

Output: `app/build/outputs/apk/lite/release/app-lite-arm64-v8a-release.apk` (name may vary
with splits). Debug variant: `assembleLiteDebug`.

The `Build Lite` GitHub workflow also builds this APK as a downloadable artifact. Unless
the four `SIGNING_*` repository secrets are set, CI signs with an ephemeral key generated
per run: the APK installs and runs, but the next CI build has a different signature, so
updating in place requires uninstalling Lite first (the standard app is untouched). For a
permanent install identity, build locally or add the signing secrets to the fork.

## Installing alongside the original

- Package: `app.gyrolet.mpvrx.lite` — updating or uninstalling lite never touches the
  standard install, and vice versa.
- Library files on shared storage are visible to both apps; each keeps its own settings,
  history and thumbnail cache (lite ignores thumbnails entirely).
- Both apps' TV remote servers try port 47821 first and fall back to a free ephemeral
  port, so running both at once degrades gracefully instead of failing.

## What lite changes

**Browser (the worst-jank surface on this hardware)**

- Folders (Home) + paste-a-link (Network) tabs only. Music, Jellyfin and Profile tabs are
  filtered out before the pager is built, and the music library ViewModel is never created.
- No video thumbnails anywhere: `ThumbnailRepository` refuses decode/disk/network work,
  folder generation and the `FastThumbnails` warmup never start, and cards take their
  icon+name layout. (Single on-demand artwork for the player/widget is unaffected.)
- Zero blur/animation: solid navigation bar with no Haze capture&nbsp;—&nbsp;no Liquid Glass, no
  progressive blur, no popup/toast backdrop blur, no wallpaper decode or animated
  background. `AppMotion` policy reports reduced motion, killing press/dialog/page springs.

**Player**

- Hardware decode first, software fallback second: `hwdec=mediacodec,mediacodec-copy,no`
  with `hwdec-codecs` limited to what `MediaCodecList` reports as hardware on the device.
  8-bit H.264/HEVC/VP9 run on the DSP; streams it cannot do — 10-bit HEVC, AV1 — fall
  through to software decode instead of failing or forcing the embed path. MediaCodec
  embed stays off in lite for exactly that reason.
- OpenGL `gpu` VO only (no Vulkan, no gpu-next): there is no usable Vulkan 1.3 path on
  Android 10 / PowerVR GE8320 silicon, and gpu-next costs more than it saves here.
- Forced off regardless of settings: Anime4K shaders, HDR-toys output, motion
  interpolation, GPU/CPU debanding, Ambient mode.
- Keyframe seeking (`hr-seek=no`): sample-accurate seeking re-decodes from the previous
  keyframe on every jump — the most expensive seek a 1080p HEVC file has on this SoC.
- Never keeps the screen on while paused.
- Network demuxer cache 32 MiB instead of 64 MiB; reconnect/TLS behavior unchanged.
- Position polling halved-or-slower (250 ms with controls visible, 1 s playing hidden,
  2 s paused) — fewer JNI reads and seekbar recompositions per minute.

**Process/background**

- libmpv core reaped after 2 idle minutes instead of 20.
- No yt-dlp or torrent payloads in the APK (direct https links and local files do not
  need them), and no in-app updater polling (`ENABLE_UPDATE_FEATURE=false`).

## What lite deliberately keeps

- Wyzie online subtitle search, exactly as in standard builds (plain HTTPS API; it never
  depended on yt-dlp).
- Folder prev/next buttons (`playlist-prev`/`playlist-next` through the existing
  `hasPrevious()/hasNext()` session playlist) and the full gesture set: double-tap seek,
  swipe volume/brightness, pinch zoom.
- PiP, background audio, cast, screenshots, bookmarks and resume position.
- Local file browsing and "open with" intents; https direct-file links, HLS and m3u
  playlists via the Network tab.

## Trade-offs to expect

- Folder lists are icon+name: faster scrolling and near-zero thumbnail CPU, but you lose
  visual scanning.
- Seeks land on keyframes, so the picture may jump a few seconds from the tapped position
  on files with sparse keyframes.
- 10-bit HEVC / AV1 play in software: on a Helio A22 expect dropped frames at 1080p.
  Hardware handles 1080p 8-bit H.264/HEVC, which is the battery-optimal path.
- No in-app update checks: reinstall the lite APK to update.

## Why not an XML rewrite?

The video renders into a native `SurfaceView` (`MPVView`) in every flavor; Compose only
draws controls around it. On this GPU the costs are frame decode/scaling, backdrop blur
(raster + offscreen copies) and thumbnail decode — none of which XML removes, and a
rewrite would discard the existing prev/next, Wyzie and gesture machinery. Lite instead
removes the per-frame GPU work itself while keeping the codebase.

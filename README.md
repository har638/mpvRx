# SmoothPlay

A fast, battery-friendly video player for low-end Android phones, built around libmpv.
Optimized for devices like the Infinix Hot 9 Play (Android 10, 3 GB RAM, arm64-v8a).

## What it does

- **Fast browsing** — folders and videos come from Android's MediaStore index:
  no storage scanning, no thumbnail generation, plain text rows.
- **Battery-friendly playback** — hardware decode first with software fallback
  for 10-bit HEVC/H264 and AV1 (no blocky quality loss), no Vulkan/shaders/HDR,
  keyframe seeking, frame-drop instead of heat. If a video output method fails
  on a device, SmoothPlay automatically retries with the next method
  (OpenGL → MediaCodec surface → software).
- **Simple controls** — big Prev/Play/Next buttons that walk the current folder,
  tap to show/hide controls, double-tap sides to seek, horizontal swipe to scrub,
  vertical swipe for volume/brightness, pinch to zoom.
- **Resume** per file, **https link playback** (paste, share, or open-with;
  direct files and .m3u playlists), and **online subtitle search** via Wyzie
  with automatic season/episode detection from filenames.
- **Settings** for resume, auto-next, keep-screen-on, video output, decoder,
  seek step, and subtitle language.

## Build

Requires JDK 17 and the Android SDK (platform 37.2):

```bash
./gradlew :smoothplay:testDebugUnitTest :smoothplay:lintDebug :smoothplay:assembleRelease
```

GitHub Actions (`.github/workflows/build-smoothplay.yml`) runs unit tests,
lint, the release build, an APK-contents check, and signs the APK
(repository `SIGNING_*` secrets if present, otherwise an ephemeral CI key).
The installable artifact is uploaded as `smoothplay-arm64-release`.

## Notes

- Package: `app.smoothplay` · arm64-v8a only · minSdk 26 · targetSdk 34
- Engine: prebuilt `mpvlib-no-vulkan` AAR (OpenGL) from the version catalog.

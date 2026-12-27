# Players — three battle-tested stock video players

This repo previously contained **SmoothPlay**, a hand-written player that
accumulated too many bugs. It has been scratched. What remains is a CI
pipeline that produces **three stock upstream players** — proven codebases,
nothing hand-rolled — with three different playback backends, and verifies
every APK on a real (emulated) Android 10 device before it is delivered.

| APK artifact | Player | Backend | Source / pin |
|---|---|---|---|
| `nextplayer-exoplayer` | [NextPlayer](https://github.com/anilbeesetti/nextplayer) | ExoPlayer / Media3 (MediaCodec HW decode) | Built **from source** in CI at tag `v0.22.0`, `release-with-debug-signing` build type |
| `mpv-libmpv` | [mpv-android](https://github.com/mpv-android/mpv-android) | libmpv (`hwdec=mediacodec`) | Official release APKs, tag `2026-09-17`, SHA-256 pinned in the workflow |
| `vlc-libvlc` | [VLC for Android](https://www.videolan.org/vlc/download-android.html) | libVLC (MediaCodec HW decode where available) | Official APKs from `download.videolan.org`, SHA-256 recorded per run |

Each artifact contains an **arm64-v8a** APK (for real phones) and an
**x86_64** APK (for the emulator verification below).

## Verification (every push)

`.github/workflows/players.yml` runs four jobs:

1. **nextplayer** — clones NextPlayer at the pinned tag and builds the
   minified release APKs (per-ABI splits).
2. **mpv** — downloads the official mpv-android release APKs and verifies
   their SHA-256 against the digests published with the GitHub release
   (hard-pinned in the workflow).
3. **vlc** — downloads the official VLC APKs from videolan.org and records
   their SHA-256.
4. **verify** — boots an Android 10 (API 29) x86_64 emulator, then for each
   player: checks APK metadata and signature (`aapt`/`apksigner`), installs
   it, grants storage permission, launches it with a `VIEW` intent on a
   sample video (`test-assets/sample.mp4`), and asserts the process stays
   alive with its own activity in the foreground and no `FATAL EXCEPTION`
   for its package in logcat. Results land in `verification-report.md`
   (uploaded as the `verification-report` artifact, and committed to the
   branch when a run fails).

"Verified" here means: the exact APK bytes delivered install, launch, and
play-intent cleanly on Android 10 with zero crashes. These are stock
upstreams used by millions of people — the pipeline's job is to prove the
artifacts we hand you are intact and working, not to re-test millions of
users' worth of playback scenarios.

## Battery efficiency

All three use hardware decode, but they differ in overhead:

- **NextPlayer / ExoPlayer (recommended default)** — Media3 renders
  MediaCodec output surface-to-surface with zero copies and no extra
  threads copying frames. Generally the most battery-efficient path, and
  the player is a polished, actively maintained frontend (folder browsing,
  PiP, gesture controls, subtitle/audio track selection, playback speed).
- **mpv-android / libmpv** — also hardware-decodes via `mediacodec`, but
  mpv's rendering pipeline (especially with its OpenGL VO) adds CPU work
  versus a pure surface pipeline. Its strength is format flexibility and
  fine-grained control, not minimal power draw.
- **VLC / libVLC** — hardware decode via MediaCodec is used where the
  device allows; on some devices/chips VLC falls back to copy-back or
  software paths that cost noticeably more power.

If battery life is the priority, start with NextPlayer.

## Signing notes

- NextPlayer CI builds are signed with the **debug key** (upstream's
  `release-with-debug-signing` build type; package id ends in `.release`).
  Installs and works like the real app; it just won't update in place over
  an official store build (different signature/package suffix).
- mpv-android and VLC artifacts are the **officially signed** upstream
  release APKs, byte-identical to upstream downloads (SHA-256 checked for
  mpv; recorded for VLC).

## Updating the pins

- NextPlayer: bump the tag in `players.yml` (`ref: vX.Y.Z` in the
  nextplayer job).
- mpv-android: bump `MPV_TAG` and the two `MPV_*_SHA256` values from the
  new GitHub release's asset digests.
- VLC: always tracks videolan.org `latest`; the version string is parsed
  from the asset filename and recorded in the run logs.

## Layout

- `.github/workflows/players.yml` — build/fetch/verify pipeline
- `test-assets/sample.mp4` — tiny 2 s H.264 clip used by the playback smoke test

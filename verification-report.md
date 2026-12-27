# Player verification report

- Commit: ded5d7eba96ce8d56a6bd07d272c5f8c8a5aac52
- Date: 2026-12-27T16:39:43+00:00
- Emulator: API 29 (Android 10) google_apis x86_64, SwiftShader

PASS = APK installs, answers a VIEW intent for the sample video,
its process stays alive with its own activity in the foreground,
and no FATAL EXCEPTION for its package appears in logcat.

### NextPlayer (ExoPlayer backend)
- APK: `apks/nextplayer-exoplayer/nextplayer-x86_64.apk`
- Package: `dev.anilbeesetti.nextplayer.release`
- package: name='dev.anilbeesetti.nextplayer.release' versionCode='79' versionName='0.22.0' platformBuildVersionName='17' platformBuildVersionCode='37' compileSdkVersion='37' compileSdkVersionCodename='17'
- sdkVersion:'24'
- targetSdkVersion:'37'
- native-code: 'x86_64'
- Signature: valid
- Install: OK
- resolve diagnostics:
No options specified  

ERROR: apk is not a recognized option
apkanalyzer exited nonzero
- manifest head:
- Resolved player activity: `<none, implicit fallback>`
- Playback URI: `file:///sdcard/Android/data/dev.anilbeesetti.nextplayer.release/files/sample.mp4`
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Android/data/dev.anilbeesetti.nextplayer.release/files/sample.mp4 typ=video/mp4 flg=0x10000001 }
- Process alive: no
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity de40a39 pid=2609`
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity de40a39 pid=2609
  ACTIVITY android/com.android.internal.app.ResolverActivity 4a8aa1b pid=5858
- Verdict: **FAIL**

### mpv-android (libmpv backend)
- APK: `apks/mpv-libmpv/mpv-x86_64.apk`
- Package: `is.xyz.mpv`
- package: name='is.xyz.mpv' versionCode='4048' versionName='2026-09-17-release' platformBuildVersionName='16' platformBuildVersionCode='36' compileSdkVersion='36' compileSdkVersionCodename='16'
- sdkVersion:'23'
- targetSdkVersion:'36'
- native-code: 'x86_64'
- Signature: valid
- Install: OK
- Using fallback activity: `.MPVActivity`
- resolve diagnostics:
No options specified  

ERROR: apk is not a recognized option
apkanalyzer exited nonzero
- manifest head:
- Resolved player activity: `.MPVActivity`
- Playback URI: `file:///sdcard/Android/data/is.xyz.mpv/files/sample.mp4`
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Android/data/is.xyz.mpv/files/sample.mp4 typ=video/mp4 flg=0x10000001 cmp=is.xyz.mpv/.MPVActivity }
- Process alive: 6421
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity de40a39 pid=2609`
- Fatal crashes mentioning package: 0
- Verdict: **FAIL**

### VLC (libVLC backend)
- APK: `apks/vlc-libvlc/vlc-x86_64.apk`
- Package: `org.videolan.vlc`
- package: name='org.videolan.vlc' versionCode='13070108' versionName='3.7.1' platformBuildVersionName='16' platformBuildVersionCode='36' compileSdkVersion='36' compileSdkVersionCodename='16'
- sdkVersion:'17'
- targetSdkVersion:'36'
- native-code: 'x86_64'
- Signature: valid
- Install: OK
- Using fallback activity: `.gui.video.VideoPlayerActivity`
- resolve diagnostics:
No options specified  

ERROR: apk is not a recognized option
apkanalyzer exited nonzero
- manifest head:
- Resolved player activity: `.gui.video.VideoPlayerActivity`
- Playback URI: `file:///sdcard/Android/data/org.videolan.vlc/files/sample.mp4`
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Android/data/org.videolan.vlc/files/sample.mp4 typ=video/mp4 flg=0x10000001 cmp=org.videolan.vlc/.gui.video.Vid
- Process alive: 7144
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity de40a39 pid=2609`
- Fatal crashes mentioning package: 0
- Verdict: **FAIL**

## Summary
Failures: 3

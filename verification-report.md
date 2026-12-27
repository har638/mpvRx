# Player verification report

- Commit: 3ea1392ad13097d53c5548d435b2d98885f56d6e
- Date: 2026-12-27T16:50:44+00:00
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
- Resolved player activity: `        A: android:name(0x01010003)=`
- Playback URI: `file:///sdcard/Android/data/dev.anilbeesetti.nextplayer.release/files/sample.mp4`
- VIEW intent: /system/bin/sh: syntax error: unexpected '('
- Player activity reached foreground: 0
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 5ce8bdc pid=2659`
- Resumed activity line: `    mResumedActivity: ActivityRecord{5ce8bdc u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t5}`
- Process alive: no
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 5ce8bdc pid=2659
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
- Resolved player activity: `        A: android:name(0x01010003)=`
- Playback URI: `file:///sdcard/Android/data/is.xyz.mpv/files/sample.mp4`
- VIEW intent: /system/bin/sh: syntax error: unexpected '('
- Player activity reached foreground: 0
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 5ce8bdc pid=2659`
- Resumed activity line: `    mResumedActivity: ActivityRecord{5ce8bdc u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t5}`
- Process alive: no
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 5ce8bdc pid=2659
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
- Resolved player activity: `        A: android:name(0x01010003)=`
- Playback URI: `file:///sdcard/Android/data/org.videolan.vlc/files/sample.mp4`
- VIEW intent: /system/bin/sh: syntax error: unexpected '('
- Player activity reached foreground: 0
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 5ce8bdc pid=2659`
- Resumed activity line: `    mResumedActivity: ActivityRecord{5ce8bdc u0 com.google.android.apps.nexuslauncher/.NexusLauncherActivity t5}`
- Process alive: no
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 5ce8bdc pid=2659
- Verdict: **FAIL**

## Summary
Failures: 3

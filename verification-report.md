# Player verification report

- Commit: 4eb1f12896270ac040fa816cf080172da292fb1f
- Date: 2026-12-27T16:16:51+00:00
- Emulator: API 29 (Android 10) google_apis x86_64, SwiftShader

PASS = APK installs, answers a VIEW intent for the sample video,
its process stays alive with its own activity in the foreground,
and no FATAL EXCEPTION for its package appears in logcat.

- Playback URI: `file:///sdcard/Movies/sample.mp4`

### NextPlayer (ExoPlayer backend)
- APK: `apks/nextplayer-exoplayer/nextplayer-x86_64.apk`
- Package: `dev.anilbeesetti.nextplayer.release`
- package: name='dev.anilbeesetti.nextplayer.release' versionCode='79' versionName='0.22.0' platformBuildVersionName='17' platformBuildVersionCode='37' compileSdkVersion='37' compileSdkVersionCodename='17'
- sdkVersion:'24'
- targetSdkVersion:'37'
- native-code: 'x86_64'
- Signature: valid
- Install: OK
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Movies/sample.mp4 typ=video/mp4 flg=0x10000001 }
- Process alive: no
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 1fd4fa4 pid=2621`
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 1fd4fa4 pid=2621
  ACTIVITY android/com.android.internal.app.ResolverActivity 5d868ef pid=6073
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
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Movies/sample.mp4 typ=video/mp4 flg=0x10000001 }
- Process alive: no
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 1fd4fa4 pid=2621`
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 1fd4fa4 pid=2621
  ACTIVITY android/com.android.internal.app.ResolverActivity 3c77502 pid=6073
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
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Movies/sample.mp4 typ=video/mp4 flg=0x10000001 }
- Process alive: no
- Top activity: `  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 1fd4fa4 pid=2621`
- Fatal crashes mentioning package: 0
- dumpsys activity top (process not found):
  ACTIVITY com.google.android.apps.nexuslauncher/.NexusLauncherActivity 1fd4fa4 pid=2621
  ACTIVITY android/com.android.internal.app.ResolverActivity 949974c pid=6073
- Verdict: **FAIL**

## Summary
Failures: 3

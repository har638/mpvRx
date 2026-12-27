# Player verification report

- Commit: 988007155cc713bff8fdc1fc0c8dcd110c4b8000
- Date: 2026-12-27T15:38:57+00:00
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
- VIEW intent: Starting: Intent { act=android.intent.action.VIEW dat=file:///sdcard/Movies/sample.mp4 typ=video/mp4 flg=0x10000001 }

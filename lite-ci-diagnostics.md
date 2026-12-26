# Lite CI diagnostics

Run: https://github.com/har638/mpvRx/actions/runs/51900467829
Commit: a2abec26ff951eac9fd84cb27f16404b30e7e1ee

## Compiler / Gradle errors
```
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/App.kt:56:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/App.kt:596:9 Unresolved reference 'FastThumbnails'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:23:42 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:995:9 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:995:59 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:997:9 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:999:12 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:999:12 Cannot infer type for type parameter 'R'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:999:18 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:1002:36 Unresolved reference 'sourceUrl'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:1005:25 Unresolved reference 'getOrNull'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:1005:38 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:1005:38 Cannot infer type for type parameter 'R'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:1005:44 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/database/repository/PlaylistRepository.kt:1006:44 Unresolved reference 'exceptionOrNull'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DomainModule.kt:16:41 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DomainModule.kt:147:5 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DomainModule.kt:147:14 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DownloadModule.kt:16:42 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DownloadModule.kt:33:5 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DownloadModule.kt:33:14 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DownloadModule.kt:33:52 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DownloadModule.kt:33:59 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/di/DownloadModule.kt:34:45 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:19:41 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:427:9 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:428:11 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:428:99 Cannot infer type for value parameter 'bytes'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:428:106 Cannot infer type for value parameter 'total'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:428:113 Cannot infer type for value parameter 'speed'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:435:19 Suspension functions can only be called within coroutine body.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/AppDownloadManager.kt:435:50 Suspension functions can only be called within coroutine body.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/LinkDownloadCoordinator.kt:14:42 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/LinkDownloadCoordinator.kt:24:28 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/LinkDownloadCoordinator.kt:43:7 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/download/LinkDownloadCoordinator.kt:74:21 Unresolved reference 'enqueue'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/thumbnail/ThumbnailRepository.kt:35:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/thumbnail/ThumbnailRepository.kt:895:11 Unresolved reference 'FastThumbnails'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/domain/thumbnail/ThumbnailRepository.kt:1684:7 Unresolved reference 'FastThumbnails'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/CrashActivity.kt:81:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/CrashActivity.kt:261:27 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/CrashActivity.kt:268:24 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/CrashActivity.kt:270:31 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/DebugLogRepository.kt:15:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/DebugLogRepository.kt:419:18 Unresolved reference 'MPVLib'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/DebugLogRepository.kt:420:18 Unresolved reference 'MPVLib'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/DebugLogRepository.kt:421:18 Unresolved reference 'MPVLib'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/presentation/crash/DebugLogRepository.kt:422:18 Unresolved reference 'MPVLib'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/cards/PlaylistCard.kt:73:42 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/cards/PlaylistCard.kt:237:7 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/cards/PlaylistCard.kt:237:54 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/components/MiniPlayer.kt:161:21 Property delegate must have a 'getValue(Nothing?, KProperty0<??? (Unknown type for type parameter T)>)' method. None of the following functions is applicable:
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/components/MiniPlayer.kt:161:24 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/components/MiniPlayer.kt:161:63 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:80:41 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:102:42 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:150:49 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:196:19 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:197:17 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:203:15 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:214:11 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:214:47 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:616:17 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/networkstreaming/NetworkStreamingScreen.kt:616:52 Cannot infer type for value parameter 'log'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:48:42 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:81:7 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:82:7 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:93:15 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:97:47 Unresolved reference 'entries' on receiver of type 'Nothing'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:98:44 Unresolved reference 'url'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:99:42 Unresolved reference 'title'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:102:25 Unresolved reference 'thumbnailUrl'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:125:41 Unresolved reference 'thumbnailUrl'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:126:43 Unresolved reference 'thumbnailUrl'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/browser/sheets/PlayLinkSheet.kt:161:13 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/components/AppToastHost.kt:378:34 Argument type mismatch: actual type is 'HazeState?', but 'HazeState' was expected.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:79:42 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:124:34 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:130:31 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:130:57 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:130:83 Null cannot be a value of a non-null type 'uninferred T (of fun <T> mutableStateOf)'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:135:34 Unresolved reference 'jobs'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:155:30 Cannot infer type for type parameter 'V'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:156:36 Overload resolution ambiguity between candidates:
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:156:87 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:161:16 Overload resolution ambiguity between candidates:
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:171:24 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:172:32 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:172:67 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:177:7 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:177:56 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:177:68 Unresolved reference 'YtdlpDownloadEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:185:65 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:201:74 Unresolved reference 'id'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:313:69 Overload resolution ambiguity between candidates:
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:314:69 Unresolved reference 'it'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:315:58 Function invocation 'size(...)' expected.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:322:21 Cannot infer type for implicit value parameter 'it'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:322:24 Cannot infer type for value parameter 'job'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/downloads/DownloadsScreen.kt:322:44 Unresolved reference 'id'.
```

## Log tail
```
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/CurrentChapter.kt:65:20 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/CurrentChapter.kt:65:45 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/PlayerUpdates.kt:84:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/PlayerUpdates.kt:332:65 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/PlayerUpdates.kt:372:66 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/Seekbar.kt:139:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/Seekbar.kt:2411:16 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/Seekbar.kt:2428:16 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/Seekbar.kt:2594:18 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/Seekbar.kt:2594:50 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/ChaptersSheet.kt:56:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/ChaptersSheet.kt:168:11 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/ChaptersSheet.kt:205:9 Unresolved reference 'Utils'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/VideoQualitySheet.kt:65:15 Property delegate must have a 'getValue(Nothing?, KProperty0<??? (Unknown type for type parameter T)>)' method. None of the following functions is applicable:
fun <T> State<T>.getValue(thisObj: Any?, property: KProperty<*>): T
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/VideoQualitySheet.kt:65:18 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/VideoQualitySheet.kt:65:18 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/player/controls/components/sheets/VideoQualitySheet.kt:66:6 Cannot infer type for type parameter 'T'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:40:42 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:68:27 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:71:5 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:99:39 Unresolved reference 'isInstalled'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:103:25 Unresolved reference 'channel'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:107:27 Unresolved reference 'channel'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:159:37 Unresolved reference 'channel'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:160:17 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:162:17 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/preferences/YtdlpManagerSections.kt:174:37 Unresolved reference 'YtdlpManager'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:13:41 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:65:39 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:107:28 Cannot infer type for type parameter 'R'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:107:56 Unresolved reference 'discardPreparation'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:114:47 Cannot infer type for type parameter 'R'. Specify it explicitly.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:114:75 Unresolved reference 'discardPreparation'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:122:48 Unresolved reference 'prepareTorrent'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/ui/torrent/TorrentSelectionViewModel.kt:280:31 Unresolved reference 'TorrentStreamingEngine'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/utils/media/MediaUtils.kt:32:37 Unresolved reference 'torrentSelectionActivityClass'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/utils/media/MediaUtils.kt:34:8 Unresolved reference 'is'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/utils/media/MediaUtils.kt:402:9 Unresolved reference 'torrentSelectionActivityClass'.
e: file:///home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/utils/media/MediaUtils.kt:676:24 Unresolved reference 'Utils'.

> Task :app:compileLiteDebugKotlin FAILED
> Task :app:copyRoomSchemas NO-SOURCE
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_3-1798261771046.json

[Incubating] Problems report is available at: file:///home/runner/work/mpvRx/mpvRx/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Execution failed for task ':app:compileLiteDebugKotlin' (registered by plugin 'com.android.internal.application').
> A failure occurred while executing org.jetbrains.kotlin.compilerRunner.btapi.BuildToolsApiCompilationWork
   > Kotlin compiler: UNRESOLVED_IMPORT
       Kotlin compiler error
         Unresolved reference 'is'.
         Location: /home/runner/work/mpvRx/mpvRx/app/src/main/java/app/gyrolet/mpvrx/App.kt:56

* Try:
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

* Exception is:
org.gradle.api.tasks.TaskExecutionException: Execution failed for task ':app:compileLiteDebugKotlin' (registered by plugin 'com.android.internal.application').
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.lambda$doExecute$1(DefaultTaskNodeExecutor.java:367)
	at org.gradle.internal.Try$Failure.ifSuccessfulOrElse(Try.java:288)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.doExecute(DefaultTaskNodeExecutor.java:365)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeTrackingTaskIdentity(DefaultTaskNodeExecutor.java:332)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeFinalizingProperties(DefaultTaskNodeExecutor.java:318)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeSkippingWithNoActions(DefaultTaskNodeExecutor.java:289)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeSkippingOnlyIf(DefaultTaskNodeExecutor.java:272)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeCatchingFailures(DefaultTaskNodeExecutor.java:228)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeWithFallbackOperationId(DefaultTaskNodeExecutor.java:197)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.executeWithLifecycle(DefaultTaskNodeExecutor.java:171)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.access$000(DefaultTaskNodeExecutor.java:67)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor$1.run(DefaultTaskNodeExecutor.java:136)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:30)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:27)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:67)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:167)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.run(DefaultBuildOperationRunner.java:48)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.execute(DefaultTaskNodeExecutor.java:133)
	at org.gradle.execution.plan.LocalTaskNode.execute(LocalTaskNode.java:229)
	at org.gradle.execution.DefaultBuildWorkExecutor.lambda$executePlan$0(DefaultBuildWorkExecutor.java:153)
	at org.gradle.execution.plan.DefaultPlanExecutor$ExecutorWorker.lambda$execute$0(DefaultPlanExecutor.java:476)
	at org.gradle.internal.operations.CurrentBuildOperationRef.with(CurrentBuildOperationRef.java:85)
	at org.gradle.execution.plan.DefaultPlanExecutor$ExecutorWorker.execute(DefaultPlanExecutor.java:475)
	at org.gradle.execution.plan.DefaultPlanExecutor$ExecutorWorker.run(DefaultPlanExecutor.java:392)
	at org.gradle.internal.concurrent.ExecutorPolicy$CatchAndRecordFailures.onExecute(ExecutorPolicy.java:65)
	at org.gradle.internal.concurrent.AbstractManagedExecutor$1.run(AbstractManagedExecutor.java:47)
Caused by: org.gradle.workers.internal.DefaultWorkerExecutor$WorkExecutionException: A failure occurred while executing org.jetbrains.kotlin.compilerRunner.btapi.BuildToolsApiCompilationWork
	at org.gradle.workers.internal.DefaultWorkerExecutor$WorkItemExecution.waitForCompletion(DefaultWorkerExecutor.java:273)
	at org.gradle.internal.work.DefaultAsyncWorkTracker.lambda$waitForItemsAndGatherFailures$2(DefaultAsyncWorkTracker.java:132)
	at org.gradle.internal.Factories$1.create(Factories.java:30)
	at org.gradle.internal.work.DefaultWorkerLeaseService.lambda$withoutLocksBlocking$0(DefaultWorkerLeaseService.java:401)
	at org.gradle.internal.work.ResourceLockStatistics$1.measure(ResourceLockStatistics.java:43)
	at org.gradle.internal.work.DefaultWorkerLeaseService.withoutLocksBlocking(DefaultWorkerLeaseService.java:396)
	at org.gradle.internal.work.DefaultWorkerLeaseService.blocking(DefaultWorkerLeaseService.java:256)
	at org.gradle.internal.work.DefaultWorkerLeaseService.blocking(DefaultWorkerLeaseService.java:238)
	at org.gradle.internal.work.DefaultAsyncWorkTracker.lambda$waitForItemsAndGatherFailures$1(DefaultAsyncWorkTracker.java:128)
	at org.gradle.internal.Factories$1.create(Factories.java:30)
	at org.gradle.internal.resources.MultiLockRegistry.whileDisallowingLockChanges(MultiLockRegistry.java:83)
	at org.gradle.internal.work.DefaultWorkerLeaseService.whileDisallowingProjectLockChanges(DefaultWorkerLeaseService.java:261)
	at org.gradle.internal.work.DefaultAsyncWorkTracker.waitForItemsAndGatherFailures(DefaultAsyncWorkTracker.java:127)
	at org.gradle.internal.work.DefaultAsyncWorkTracker.waitForItemsAndGatherFailures(DefaultAsyncWorkTracker.java:93)
	at org.gradle.internal.work.DefaultAsyncWorkTracker.waitForAll(DefaultAsyncWorkTracker.java:79)
	at org.gradle.internal.work.DefaultAsyncWorkTracker.waitForCompletion(DefaultAsyncWorkTracker.java:67)
	at org.gradle.api.internal.tasks.execution.TaskExecution$3.run(TaskExecution.java:282)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:30)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$1.execute(DefaultBuildOperationRunner.java:27)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:67)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:167)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.run(DefaultBuildOperationRunner.java:48)
	at org.gradle.api.internal.tasks.execution.TaskExecution.executeAction(TaskExecution.java:259)
	at org.gradle.api.internal.tasks.execution.TaskExecution.executeActions(TaskExecution.java:242)
	at org.gradle.api.internal.tasks.execution.TaskExecution.executeWithPreviousOutputFiles(TaskExecution.java:225)
	at org.gradle.api.internal.tasks.execution.TaskExecution.execute(TaskExecution.java:191)
	at org.gradle.internal.execution.steps.ExecuteStep.executeInternal(ExecuteStep.java:167)
	at org.gradle.internal.execution.steps.ExecuteStep.access$000(ExecuteStep.java:47)
	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:137)
	at org.gradle.internal.execution.steps.ExecuteStep$1.call(ExecuteStep.java:134)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:210)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:205)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:67)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:167)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:54)
	at org.gradle.internal.execution.steps.ExecuteStep.execute(ExecuteStep.java:134)
	at org.gradle.internal.execution.steps.ExecuteStep$Mutable.execute(ExecuteStep.java:80)
	at org.gradle.internal.execution.steps.CancelExecutionStep.execute(CancelExecutionStep.java:42)
	at org.gradle.internal.execution.steps.TimeoutStep.executeWithoutTimeout(TimeoutStep.java:75)
	at org.gradle.internal.execution.steps.TimeoutStep.execute(TimeoutStep.java:55)
	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:51)
	at org.gradle.internal.execution.steps.PreCreateOutputParentsStep.execute(PreCreateOutputParentsStep.java:29)
	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:67)
	at org.gradle.internal.execution.steps.RemovePreviousOutputsStep.executeMutable(RemovePreviousOutputsStep.java:39)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:42)
	at org.gradle.internal.execution.steps.BroadcastChangingOutputsStep.execute(BroadcastChangingOutputsStep.java:24)
	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:69)
	at org.gradle.internal.execution.steps.CaptureOutputsAfterExecutionStep.execute(CaptureOutputsAfterExecutionStep.java:46)
	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:39)
	at org.gradle.internal.execution.steps.ResolveInputChangesStep.executeMutable(ResolveInputChangesStep.java:28)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithoutCache(BuildCacheStep.java:189)
	at org.gradle.internal.execution.steps.BuildCacheStep.executeAndStoreInCache(BuildCacheStep.java:145)
	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$executeWithCache$3(BuildCacheStep.java:104)
	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$executeWithCache$1(BuildCacheStep.java:104)
	at org.gradle.internal.Try$Success.map(Try.java:170)
	at org.gradle.internal.execution.steps.BuildCacheStep.executeWithCache(BuildCacheStep.java:88)
	at org.gradle.internal.execution.steps.BuildCacheStep.lambda$execute$0(BuildCacheStep.java:75)
	at org.gradle.internal.Either$Left.fold(Either.java:116)
	at org.gradle.internal.execution.caching.CachingState.fold(CachingState.java:62)
	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:74)
	at org.gradle.internal.execution.steps.BuildCacheStep.execute(BuildCacheStep.java:49)
	at org.gradle.internal.execution.steps.StoreExecutionStateStep.executeMutable(StoreExecutionStateStep.java:46)
	at org.gradle.internal.execution.steps.StoreExecutionStateStep.executeMutable(StoreExecutionStateStep.java:35)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.executeBecause(SkipUpToDateStep.java:75)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.lambda$execute$2(SkipUpToDateStep.java:53)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:53)
	at org.gradle.internal.execution.steps.SkipUpToDateStep.execute(SkipUpToDateStep.java:35)
	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:37)
	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsFinishedStep.execute(MarkSnapshottingInputsFinishedStep.java:27)
	at org.gradle.internal.execution.steps.ResolveMutableCachingStateStep.executeDelegate(ResolveMutableCachingStateStep.java:70)
	at org.gradle.internal.execution.steps.ResolveMutableCachingStateStep.executeDelegate(ResolveMutableCachingStateStep.java:32)
	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:69)
	at org.gradle.internal.execution.steps.AbstractResolveCachingStateStep.execute(AbstractResolveCachingStateStep.java:37)
	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:63)
	at org.gradle.internal.execution.steps.ResolveChangesStep.executeMutable(ResolveChangesStep.java:34)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.ValidateStep$Mutable.executeDelegate(ValidateStep.java:78)
	at org.gradle.internal.execution.steps.ValidateStep$Mutable.executeDelegate(ValidateStep.java:64)
	at org.gradle.internal.execution.steps.ValidateStep.execute(ValidateStep.java:104)
	at org.gradle.internal.execution.steps.ValidateStep$Mutable.execute(ValidateStep.java:64)
	at org.gradle.internal.execution.steps.CaptureMutableStateBeforeExecutionStep.executeMutable(CaptureMutableStateBeforeExecutionStep.java:86)
	at org.gradle.internal.execution.steps.CaptureMutableStateBeforeExecutionStep.execute(CaptureMutableStateBeforeExecutionStep.java:65)
	at org.gradle.internal.execution.steps.CaptureMutableStateBeforeExecutionStep.execute(CaptureMutableStateBeforeExecutionStep.java:45)
	at org.gradle.internal.execution.steps.SkipEmptyMutableWorkStep.executeWithNonEmptySources(SkipEmptyMutableWorkStep.java:210)
	at org.gradle.internal.execution.steps.SkipEmptyMutableWorkStep.executeMutable(SkipEmptyMutableWorkStep.java:90)
	at org.gradle.internal.execution.steps.SkipEmptyMutableWorkStep.executeMutable(SkipEmptyMutableWorkStep.java:53)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.legacy.MarkSnapshottingInputsStartedStep.execute(MarkSnapshottingInputsStartedStep.java:38)
	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.executeMutable(LoadPreviousExecutionStateStep.java:36)
	at org.gradle.internal.execution.steps.LoadPreviousExecutionStateStep.executeMutable(LoadPreviousExecutionStateStep.java:23)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:77)
	at org.gradle.internal.execution.steps.HandleStaleOutputsStep.executeMutable(HandleStaleOutputsStep.java:43)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.lambda$executeMutable$0(AssignMutableWorkspaceStep.java:34)
	at org.gradle.api.internal.tasks.execution.TaskExecution$4.withWorkspace(TaskExecution.java:320)
	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.executeMutable(AssignMutableWorkspaceStep.java:30)
	at org.gradle.internal.execution.steps.AssignMutableWorkspaceStep.executeMutable(AssignMutableWorkspaceStep.java:21)
	at org.gradle.internal.execution.steps.MutableStep.execute(MutableStep.java:26)
	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:40)
	at org.gradle.internal.execution.steps.ChoosePipelineStep.execute(ChoosePipelineStep.java:23)
	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.lambda$execute$2(ExecuteWorkBuildOperationFiringStep.java:67)
	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:67)
	at org.gradle.internal.execution.steps.ExecuteWorkBuildOperationFiringStep.execute(ExecuteWorkBuildOperationFiringStep.java:39)
	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:46)
	at org.gradle.internal.execution.steps.IdentityCacheStep.execute(IdentityCacheStep.java:34)
	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:56)
	at org.gradle.internal.execution.steps.IdentifyStep.execute(IdentifyStep.java:38)
	at org.gradle.internal.execution.impl.DefaultExecutionEngine$1.execute(DefaultExecutionEngine.java:68)
	at org.gradle.api.internal.tasks.execution.DefaultTaskNodeExecutor.doExecute(DefaultTaskNodeExecutor.java:364)
	... 25 more
Caused by: org.jetbrains.kotlin.gradle.tasks.CompilationErrorException: Unresolved reference 'is'.
	at org.jetbrains.kotlin.gradle.plugin.diagnostics.DefaultCompilerDiagnosticsProblemsReporter.reportCompilerMessage(CompilerDiagnosticsProblemsReporter.kt:63)
	at org.jetbrains.kotlin.compilerRunner.btapi.ProblemsApiCompilerMessageRenderer.replayTo(ProblemsApiCompilerMessageRenderer.kt:88)
	at org.jetbrains.kotlin.compilerRunner.btapi.BuildToolsApiCompilationWork.execute(BuildToolsApiCompilationWork.kt:251)
	at org.gradle.workers.internal.DefaultWorkerServer.execute(DefaultWorkerServer.java:68)
	at org.gradle.workers.internal.NoIsolationWorkerFactory$1$1.create(NoIsolationWorkerFactory.java:64)
	at org.gradle.workers.internal.NoIsolationWorkerFactory$1$1.create(NoIsolationWorkerFactory.java:61)
	at org.gradle.internal.classloader.ClassLoaderUtils.executeInClassloader(ClassLoaderUtils.java:103)
	at org.gradle.workers.internal.NoIsolationWorkerFactory$1.lambda$execute$0(NoIsolationWorkerFactory.java:61)
	at org.gradle.workers.internal.AbstractWorker$1.call(AbstractWorker.java:44)
	at org.gradle.workers.internal.AbstractWorker$1.call(AbstractWorker.java:41)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:210)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$CallableBuildOperationWorker.execute(DefaultBuildOperationRunner.java:205)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:67)
	at org.gradle.internal.operations.DefaultBuildOperationRunner$2.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:167)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.execute(DefaultBuildOperationRunner.java:60)
	at org.gradle.internal.operations.DefaultBuildOperationRunner.call(DefaultBuildOperationRunner.java:54)
	at org.gradle.workers.internal.AbstractWorker.executeWrappedInBuildOperation(AbstractWorker.java:41)
	at org.gradle.workers.internal.NoIsolationWorkerFactory$1.execute(NoIsolationWorkerFactory.java:58)
	at org.gradle.workers.internal.DefaultWorkerExecutor.lambda$submitWork$1(DefaultWorkerExecutor.java:169)
	at org.gradle.internal.work.DefaultConditionalExecutionQueue$ExecutionRunner.runExecution(DefaultConditionalExecutionQueue.java:191)
	at org.gradle.internal.work.DefaultConditionalExecutionQueue$ExecutionRunner.access$600(DefaultConditionalExecutionQueue.java:112)
	at org.gradle.internal.work.DefaultConditionalExecutionQueue$ExecutionRunner$1.run(DefaultConditionalExecutionQueue.java:168)
	at org.gradle.internal.Factories$1.create(Factories.java:30)
	at org.gradle.internal.work.DefaultWorkerLeaseService.lambda$runAndReleaseLocks$0(DefaultWorkerLeaseService.java:291)
	at org.gradle.internal.work.ResourceLockStatistics$1.measure(ResourceLockStatistics.java:43)
	at org.gradle.internal.work.DefaultWorkerLeaseService.runAndReleaseLocks(DefaultWorkerLeaseService.java:289)
	at org.gradle.internal.work.DefaultWorkerLeaseService.withLocksAcquired(DefaultWorkerLeaseService.java:285)
	at org.gradle.internal.work.DefaultWorkerLeaseService.withLocks(DefaultWorkerLeaseService.java:277)
	at org.gradle.internal.work.DefaultWorkerLeaseService.runAsWorkerThread(DefaultWorkerLeaseService.java:128)
	at org.gradle.internal.work.DefaultWorkerLeaseService.runAsWorkerThread(DefaultWorkerLeaseService.java:134)
	at org.gradle.internal.work.DefaultConditionalExecutionQueue$ExecutionRunner.runBatch(DefaultConditionalExecutionQueue.java:163)
	at org.gradle.internal.work.DefaultConditionalExecutionQueue$ExecutionRunner.run(DefaultConditionalExecutionQueue.java:125)
	... 2 more


BUILD FAILED in 1m 11s
25 actionable tasks: 1 executed, 24 up-to-date
```

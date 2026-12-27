# SmoothPlay CI diagnostics

Run: https://github.com/har638/mpvRx/actions/runs/52084811393
Commit: a37f89d7f259eacc5e466c50ae970a9383ff39fb

## Compiler / Gradle errors
```
```

## Log tail
```
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.9.3/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
> Task :smoothplay:preBuild UP-TO-DATE
> Task :smoothplay:preDebugBuild UP-TO-DATE
> Task :smoothplay:generateDebugResources FROM-CACHE
> Task :smoothplay:packageDebugResources FROM-CACHE
> Task :smoothplay:processDebugNavigationResources FROM-CACHE
> Task :smoothplay:parseDebugLocalResources FROM-CACHE
> Task :smoothplay:generateDebugRFile FROM-CACHE
> Task :smoothplay:javaPreCompileDebug FROM-CACHE
> Task :smoothplay:checkDebugAarMetadata
> Task :smoothplay:mapDebugSourceSetPaths
> Task :smoothplay:compileDebugNavigationResources FROM-CACHE
> Task :smoothplay:mergeDebugResources FROM-CACHE
> Task :smoothplay:createDebugCompatibleScreenManifests
> Task :smoothplay:extractDeepLinksDebug FROM-CACHE
> Task :smoothplay:processDebugMainManifest FROM-CACHE
> Task :smoothplay:processDebugManifest FROM-CACHE
> Task :smoothplay:processDebugManifestForPackage FROM-CACHE
> Task :smoothplay:processDebugResources FROM-CACHE
> Task :smoothplay:preDebugUnitTestBuild UP-TO-DATE
> Task :smoothplay:javaPreCompileDebugUnitTest FROM-CACHE
> Task :smoothplay:compileDebugKotlin
> Task :smoothplay:compileDebugJavaWithJavac NO-SOURCE
> Task :smoothplay:bundleDebugClassesToCompileJar
> Task :smoothplay:bundleDebugClassesToRuntimeJar
> Task :smoothplay:compressDebugJavaRes FROM-CACHE
> Task :smoothplay:compileDebugUnitTestKotlin
> Task :smoothplay:compileDebugUnitTestJavaWithJavac NO-SOURCE
> Task :smoothplay:compressDebugUnitTestJavaRes FROM-CACHE
> Task :smoothplay:extractDebugUnitTestJavaRes

> Task :smoothplay:testDebugUnitTest
Test report generated at: file:///home/runner/work/mpvRx/mpvRx/smoothplay/build/reports/tests/testDebugUnitTest/index.html
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_3-1798361977802.json

BUILD SUCCESSFUL in 25s
25 actionable tasks: 9 executed, 16 from cache
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.9.3/userguide/configuration_cache_enabling.html
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.9.3/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
> Task :smoothplay:preBuild UP-TO-DATE
> Task :smoothplay:preDebugBuild UP-TO-DATE
> Task :smoothplay:generateDebugResources UP-TO-DATE
> Task :smoothplay:packageDebugResources UP-TO-DATE
> Task :smoothplay:processDebugNavigationResources UP-TO-DATE
> Task :smoothplay:parseDebugLocalResources UP-TO-DATE
> Task :smoothplay:generateDebugRFile UP-TO-DATE
> Task :smoothplay:compileDebugKotlin UP-TO-DATE
> Task :smoothplay:javaPreCompileDebug UP-TO-DATE
> Task :smoothplay:compileDebugJavaWithJavac NO-SOURCE
> Task :smoothplay:checkDebugAarMetadata UP-TO-DATE
> Task :smoothplay:mapDebugSourceSetPaths UP-TO-DATE
> Task :smoothplay:compileDebugNavigationResources UP-TO-DATE
> Task :smoothplay:mergeDebugResources UP-TO-DATE
> Task :smoothplay:createDebugCompatibleScreenManifests UP-TO-DATE
> Task :smoothplay:extractDeepLinksDebug UP-TO-DATE
> Task :smoothplay:processDebugMainManifest UP-TO-DATE
> Task :smoothplay:processDebugManifest UP-TO-DATE
> Task :smoothplay:processDebugManifestForPackage UP-TO-DATE
> Task :smoothplay:processDebugResources UP-TO-DATE
> Task :smoothplay:bundleDebugClassesToCompileJar UP-TO-DATE
> Task :smoothplay:preDebugAndroidTestBuild SKIPPED
> Task :smoothplay:generateDebugAndroidTestLintModel
> Task :smoothplay:extractProguardFiles
> Task :smoothplay:generateDebugLintReportModel
> Task :smoothplay:preDebugUnitTestBuild UP-TO-DATE
> Task :smoothplay:generateDebugUnitTestLintModel
> Task :smoothplay:lintAnalyzeDebugAndroidTest
> Task :smoothplay:lintAnalyzeDebugUnitTest
> Task :smoothplay:lintAnalyzeDebug

> Task :smoothplay:lintReportDebug
Wrote HTML report to file:///home/runner/work/mpvRx/mpvRx/smoothplay/build/reports/lint-results-debug.html
Wrote SARIF report to file:///home/runner/work/mpvRx/mpvRx/smoothplay/build/reports/lint-results-debug.sarif

> Task :smoothplay:lintDebug
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_5-1798362003328.json

BUILD SUCCESSFUL in 27s
27 actionable tasks: 9 executed, 18 up-to-date
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.9.3/userguide/configuration_cache_enabling.html
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.9.3/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
> Task :smoothplay:preBuild UP-TO-DATE
> Task :smoothplay:preReleaseBuild UP-TO-DATE
> Task :smoothplay:mergeReleaseJniLibFolders
> Task :smoothplay:checkReleaseDuplicateClasses
> Task :smoothplay:generateReleaseResources FROM-CACHE
> Task :smoothplay:packageReleaseResources FROM-CACHE
> Task :smoothplay:processReleaseNavigationResources FROM-CACHE
> Task :smoothplay:parseReleaseLocalResources FROM-CACHE
> Task :smoothplay:generateReleaseRFile FROM-CACHE
> Task :smoothplay:mergeReleaseNativeLibs

> Task :smoothplay:stripReleaseDebugSymbols
Unable to strip the following libraries, packaging them as they are: libavcodec.so, libavdevice.so, libavfilter.so, libavformat.so, libavutil.so, libc++_shared.so, libharletty_dolby_bridge.so, libharletty_dts_bridge.so, libharletty_iamf_bridge.so, libmpv.so, liborender.so, libplayer.so, libswresample.so, libswscale.so. Run with --info option to learn more.

> Task :smoothplay:extractReleaseNativeSymbolTables FROM-CACHE
> Task :smoothplay:mergeReleaseNativeDebugMetadata NO-SOURCE
> Task :smoothplay:javaPreCompileRelease FROM-CACHE
> Task :smoothplay:mergeReleaseArtProfile
> Task :smoothplay:checkReleaseAarMetadata
> Task :smoothplay:mapReleaseSourceSetPaths
> Task :smoothplay:compileReleaseNavigationResources FROM-CACHE
> Task :smoothplay:mergeReleaseResources FROM-CACHE
> Task :smoothplay:createReleaseCompatibleScreenManifests
> Task :smoothplay:extractDeepLinksRelease FROM-CACHE
> Task :smoothplay:processReleaseMainManifest FROM-CACHE
> Task :smoothplay:processReleaseManifest FROM-CACHE
> Task :smoothplay:processReleaseManifestForPackage FROM-CACHE
> Task :smoothplay:processReleaseResources FROM-CACHE
> Task :smoothplay:extractProguardFiles UP-TO-DATE
> Task :smoothplay:mergeReleaseStartupProfile
> Task :smoothplay:generateReleaseAssets UP-TO-DATE
> Task :smoothplay:mergeReleaseAssets
> Task :smoothplay:compressReleaseAssets FROM-CACHE
> Task :smoothplay:extractReleaseVersionControlInfo
> Task :smoothplay:collectReleaseDependencies
> Task :smoothplay:sdkReleaseDependencyData
> Task :smoothplay:writeReleaseAppMetadata
> Task :smoothplay:writeReleaseSigningConfigVersions
> Task :smoothplay:compileReleaseKotlin
> Task :smoothplay:compileReleaseJavaWithJavac NO-SOURCE
> Task :smoothplay:mergeReleaseGeneratedProguardFiles
> Task :smoothplay:compressReleaseJavaRes FROM-CACHE
> Task :smoothplay:mergeReleaseJavaResource
> Task :smoothplay:expandReleaseArtProfileWildcards
> Task :smoothplay:generateReleaseLintVitalReportModel
> Task :smoothplay:lintVitalAnalyzeRelease
> Task :smoothplay:lintVitalReportRelease
> Task :smoothplay:lintVitalRelease
> Task :smoothplay:minifyReleaseWithR8
> Task :smoothplay:convertShrunkResourcesToBinaryRelease FROM-CACHE
> Task :smoothplay:optimizeReleaseResources FROM-CACHE
> Task :smoothplay:compileReleaseArtProfile
> Task :smoothplay:packageRelease
> Task :smoothplay:createReleaseApkListingFileRedirect
> Task :smoothplay:assembleRelease
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_6-1798362031383.json

BUILD SUCCESSFUL in 53s
46 actionable tasks: 27 executed, 18 from cache, 1 up-to-date
Consider enabling configuration cache to speed up this build: https://docs.gradle.org/9.9.3/userguide/configuration_cache_enabling.html
```

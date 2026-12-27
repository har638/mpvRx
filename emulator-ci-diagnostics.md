# Emulator test diagnostics

Run: https://github.com/har638/mpvRx/actions/runs/52098530125
Commit: 2da45fcf3589fbe2e82cadb0de9c70671e7b3733

## setup log (errors + tail)
```
...tail...
Loading package information...                                                  Loading local repository...                                                     [                                       ] 3% Loading local repository...        [                                       ] 3% Fetch remote repository...         [=                                      ] 3% Fetch remote repository...         [=                                      ] 4% Fetch remote repository...         [=                                      ] 5% Fetch remote repository...         [==                                     ] 5% Fetch remote repository...         [==                                     ] 6% Fetch remote repository...         [==                                     ] 7% Fetch remote repository...         [==                                     ] 7% Computing updates...               [===                                    ] 8% Computing updates...               [===                                    ] 10% Computing updates...              [===                                    ] 10% Installing Android Emulator       [===                                    ] 10% Downloading emulator-linux_x64-169[====                                   ] 10% Downloading emulator-linux_x64-169[====                                   ] 11% Downloading emulator-linux_x64-169[====                                   ] 12% Downloading emulator-linux_x64-169[=====                                  ] 13% Downloading emulator-linux_x64-169[=====                                  ] 14% Downloading emulator-linux_x64-169[=====                                  ] 15% Downloading emulator-linux_x64-169[======                                 ] 15% Downloading emulator-linux_x64-169[======                                 ] 16% Downloading emulator-linux_x64-169[======                                 ] 17% Downloading emulator-linux_x64-169[=======                                ] 18% Downloading emulator-linux_x64-169[=======                                ] 19% Downloading emulator-linux_x64-169[=======                                ] 20% Downloading emulator-linux_x64-169[========                               ] 20% Downloading emulator-linux_x64-169[========                               ] 21% Downloading emulator-linux_x64-169[========                               ] 21% Unzipping...                      [========                               ] 21% Unzipping... emulator/            [========                               ] 21% Unzipping... emulator/resources/  [========                               ] 21% Unzipping... emulator/qsn         [========                               ] 21% Unzipping... emulator/emulator    [========                               ] 21% Unzipping... emulator/netsimd     [========                               ] 22% Unzipping... emulator/netsimd     [========                               ] 22% Unzipping... emulator/bin64/      [========                               ] 22% Unzipping... emulator/qemu/       [========                               ] 22% Unzipping... emulator/NOTICE.txt  [========                               ] 22% Unzipping... emulator/crashpad_han[========                               ] 22% Unzipping... emulator/source.prope[========                               ] 22% Unzipping... emulator/nimble_bridg[========                               ] 22% Unzipping... emulator/LICENSE     [========                               ] 22% Unzipping... emulator/lib/        [========                               ] 22% Unzipping... emulator/qemu-img    [========                               ] 22% Unzipping... emulator/include/    [========                               ] 22% Unzipping... emulator/NOTICE.csv  [========                               ] 22% Unzipping... emulator/lib64/      [========                               ] 22% Unzipping... emulator/emulator-che[========                               ] 22% Unzipping... emulator/crashreport [========                               ] 22% Unzipping... emulator/mksdcard    [========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/To[========                               ] 22% Unzipping... emulator/resources/ma[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/sk[========                               ] 22% Unzipping... emulator/resources/de[========                               ] 22% Unzipping... emulator/resources/ma[========                               ] 22% Unzipping... emulator/resources/po[========                               ] 22% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/resources/sk[=========                              ] 23% Unzipping... emulator/resources/ma[=========                              ] 23% Unzipping... emulator/bin64/e2fsck[=========                              ] 23% Unzipping... emulator/bin64/fsck.e[=========                              ] 23% Unzipping... emulator/bin64/tune2f[=========                              ] 23% Unzipping... emulator/bin64/resize[=========                              ] 23% Unzipping... emulator/bin64/mkfs.e[=========                              ] 23% Unzipping... emulator/qemu/linux-x[=========                              ] 24% Unzipping... emulator/qemu/linux-x[=========                              ] 25% Unzipping... emulator/qemu/linux-x[==========                             ] 25% Unzipping... emulator/qemu/linux-x[==========                             ] 26% Unzipping... emulator/qemu/linux-x[==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/rtc_serv[==========                             ] 26% Unzipping... emulator/lib/advanced[==========                             ] 26% Unzipping... emulator/lib/cmake/  [==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/control_[==========                             ] 26% Unzipping... emulator/lib/emulated[==========                             ] 26% Unzipping... emulator/lib/rtc_serv[==========                             ] 26% Unzipping... emulator/lib/emu-orig[==========                             ] 26% Unzipping... emulator/lib/hardware[==========                             ] 26% Unzipping... emulator/lib/pkgconfi[==========                             ] 26% Unzipping... emulator/lib/pc-bios/[==========                             ] 26% Unzipping... emulator/lib/snapshot[==========                             ] 26% Unzipping... emulator/lib/adb_serv[==========                             ] 26% Unzipping... emulator/lib/hostapd.[==========                             ] 26% Unzipping... emulator/lib/grpc_end[==========                             ] 26% Unzipping... emulator/lib/ca-bundl[==========                             ] 26% Unzipping... emulator/lib/ui_contr[==========                             ] 26% Unzipping... emulator/lib/snapshot[==========                             ] 26% Unzipping... emulator/lib/ice_conf[==========                             ] 26% Unzipping... emulator/lib/libflatb[==========                             ] 26% Unzipping... emulator/lib/emulator[==========                             ] 26% Unzipping... emulator/lib/waterfal[==========                             ] 26% Unzipping... emulator/lib/emulated[==========                             ] 26% Unzipping... emulator/lib/cmake/fl[==========                             ] 26% Unzipping... emulator/lib/pkgconfi[==========                             ] 26% Unzipping... emulator/lib/pc-bios/[==========                             ] 26% Unzipping... emulator/include/flat[==========                             ] 26% Unzipping... emulator/lib64/libgli[==========                             ] 26% Unzipping... emulator/lib64/libpro[==========                             ] 26% Unzipping... emulator/lib64/qt/   [==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libgfx[==========                             ] 26% Unzipping... emulator/lib64/gles_l[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/vulkan[==========                             ] 26% Unzipping... emulator/lib64/gles_s[==========                             ] 26% Unzipping... emulator/lib64/libemu[==========                             ] 26% Unzipping... emulator/lib64/libpro[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libtcm[==========                             ] 26% Unzipping... emulator/lib64/libima[==========                             ] 26% Unzipping... emulator/lib64/libc++[==========                             ] 26% Unzipping... emulator/lib64/liband[==========                             ] 26% Unzipping... emulator/lib64/libabs[==========                             ] 26% Unzipping... emulator/lib64/gles_a[==========                             ] 26% Unzipping... emulator/lib64/libsha[==========                             ] 26% Unzipping... emulator/lib64/libc++[==========                             ] 26% Unzipping... emulator/lib64/qt/res[==========                             ] 26% Unzipping... emulator/lib64/qt/lib[==========                             ] 26% Unzipping... emulator/lib64/qt/tra[==========                             ] 26% Unzipping... emulator/lib64/qt/plu[==========                             ] 26% Unzipping... emulator/lib64/qt/res[==========                             ] 27% Unzipping... emulator/lib64/qt/res[==========                             ] 27% Unzipping... emulator/lib64/qt/lib[===========                            ] 28% Unzipping... emulator/lib64/qt/lib[===========                            ] 29% Unzipping... emulator/lib64/qt/lib[===========                            ] 30% Unzipping... emulator/lib64/qt/lib[============                           ] 30% Unzipping... emulator/lib64/qt/lib[============                           ] 30% Unzipping... emulator/lib64/qt/tra[============                           ] 30% Unzipping... emulator/lib64/qt/plu[============                           ] 30% Unzipping... emulator/lib64/gles_l[============                           ] 31% Unzipping... emulator/lib64/gles_l[============                           ] 31% Unzipping... emulator/lib64/vulkan[============                           ] 32% Unzipping... emulator/lib64/vulkan[============                           ] 32% Unzipping... emulator/lib64/gles_s[============                           ] 32% Unzipping... emulator/lib64/gles_a[=============                          ] 33% Unzipping... emulator/lib64/gles_a[=====================                  ] 55% Unzipping... emulator/lib64/gles_a[=====================                  ] 55% Installing Google APIs Intel x86_6[=====================                  ] 55% Downloading x86_64-29_r13.zip... e[======================                 ] 55% Downloading x86_64-29_r13.zip... e[======================                 ] 56% Downloading x86_64-29_r13.zip... e[======================                 ] 57% Downloading x86_64-29_r13.zip... e[=======================                ] 58% Downloading x86_64-29_r13.zip... e[=======================                ] 59% Downloading x86_64-29_r13.zip... e[=======================                ] 60% Downloading x86_64-29_r13.zip... e[========================               ] 60% Downloading x86_64-29_r13.zip... e[========================               ] 61% Downloading x86_64-29_r13.zip... e[========================               ] 62% Downloading x86_64-29_r13.zip... e[=========================              ] 63% Downloading x86_64-29_r13.zip... e[=========================              ] 64% Downloading x86_64-29_r13.zip... e[=========================              ] 65% Downloading x86_64-29_r13.zip... e[==========================             ] 65% Downloading x86_64-29_r13.zip... e[==========================             ] 66% Downloading x86_64-29_r13.zip... e[==========================             ] 66% Unzipping... emulator/lib64/gles_a[==========================             ] 66% Unzipping... x86_64/              [==========================             ] 66% Unzipping... x86_64/ramdisk.img   [==========================             ] 66% Unzipping... x86_64/data/         [==========================             ] 66% Unzipping... x86_64/data/local.pro[==========================             ] 66% Unzipping... x86_64/data/misc/    [==========================             ] 66% Unzipping... x86_64/data/misc/wifi[==========================             ] 66% Unzipping... x86_64/data/misc/apns[==========================             ] 66% Unzipping... x86_64/VerifiedBootPa[==========================             ] 66% Unzipping... x86_64/kernel-ranchu [==========================             ] 66% Unzipping... x86_64/NOTICE.txt    [==========================             ] 66% Unzipping... x86_64/build.prop    [==========================             ] 66% Unzipping... x86_64/advancedFeatur[==========================             ] 66% Unzipping... x86_64/source.propert[==========================             ] 66% Unzipping... x86_64/encryptionkey.[==========================             ] 66% Unzipping... x86_64/system.img    [==========================             ] 67% Unzipping... x86_64/system.img    [===========================            ] 68% Unzipping... x86_64/system.img    [===========================            ] 69% Unzipping... x86_64/system.img    [===========================            ] 70% Unzipping... x86_64/system.img    [============================           ] 70% Unzipping... x86_64/system.img    [============================           ] 71% Unzipping... x86_64/system.img    [============================           ] 72% Unzipping... x86_64/system.img    [=============================          ] 73% Unzipping... x86_64/system.img    [=============================          ] 74% Unzipping... x86_64/system.img    [=============================          ] 75% Unzipping... x86_64/system.img    [==============================         ] 75% Unzipping... x86_64/system.img    [==============================         ] 76% Unzipping... x86_64/system.img    [==============================         ] 77% Unzipping... x86_64/system.img    [==============================         ] 77% Unzipping... x86_64/userdata.img  [==============================         ] 77% Unzipping... x86_64/vendor.img    [==============================         ] 78% Unzipping... x86_64/vendor.img    [=======================================] 100% Unzipping... x86_64/vendor.img   

```

## avd log (errors + tail)
```
...tail...
smoothplay-test
```

## boot log (errors + tail)
```
ERROR        | Unable to connect to adb daemon on port: 5037
ERROR        | Setting read-only feature 'GLAsyncSwap' to '0'
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
ERROR        | Failed to create EGL fence sync: 12288
...tail...
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
INFO         | Boot completed in 33154 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
dlopen "libcuda.so" failed!
dlopen "libcuda.so" failed!
dlopen "libcuda.so" failed!
Failed to call cuInit, cannot use nvidia cuvid decoder for h264 stream
[h264 @ 0x55f68fac4d00] no frame!
[h264 @ 0x55f68fac4d00] no frame!
[h264 @ 0x55f675cd2880] no frame!
[h264 @ 0x55f675cd2880] no frame!
INFO         | Wait for emulator (pid 2525) 20 seconds to shutdown gracefully before kill;you can set environment variable ANDROID_EMULATOR_WAIT_TIME_BEFORE_KILL(in seconds) to change the default value (20 seconds)

USER_INFO    | Snapshots have been disabled by the user, save request is ignored.
INFO         | Saving snapshot 'default_boot' took 2 ms
```

## boot-wait log (errors + tail)
```
...tail...
* daemon not running; starting now at tcp:5037
* daemon started successfully
attempt 1: devices=[List of devices attached;emulator-5554	device;;] sys.boot_completed=[]
Guest-side boot confirmed (attempt 1).
```

## preflight log (errors + tail)
```
...tail...
== preflight 2026-12-27T11:02:28+00:00 ==
List of devices attached
emulator-5554	device

1
29
== device snapshot after attempt 1 ==
List of devices attached
emulator-5554	device

6167
    * TaskRecord{bbd9e1b #11 A=app.smoothplay.test U=0 StackId=6 sz=1}
      userId=0 effectiveUid=u0a147 mCallingUid=u0a146 mUserSetupComplete=true mCallingPackage=app.smoothplay
      affinity=app.smoothplay.test
== device snapshot after attempt 2 ==
List of devices attached
emulator-5554	device

7289
    * TaskRecord{b492850 #17 A=app.smoothplay.test U=0 StackId=12 sz=1}
      userId=0 effectiveUid=u0a147 mCallingUid=u0a146 mUserSetupComplete=true mCallingPackage=app.smoothplay
      affinity=app.smoothplay.test
```

## gradle log (errors + tail)
```
...tail...
  Caching has been disabled for the task
Skipping task ':smoothplay:writeDebugAndroidTestSigningConfigVersions' as it is up-to-date.
Resolve mutations for :smoothplay:packageDebugAndroidTest (Thread[Execution worker,5,main]) started.
:smoothplay:packageDebugAndroidTest (Thread[Execution worker,5,main]) started.

> Task :smoothplay:packageDebugAndroidTest UP-TO-DATE
Custom actions are attached to task ':smoothplay:packageDebugAndroidTest'.
Caching disabled for task ':smoothplay:packageDebugAndroidTest' because:
  Build cache is disabled
  Caching has been disabled for the task
Skipping task ':smoothplay:packageDebugAndroidTest' as it is up-to-date.
Resolve mutations for :smoothplay:createDebugAndroidTestApkListingFileRedirect (Thread[Execution worker Thread 2,5,main]) started.
:smoothplay:createDebugAndroidTestApkListingFileRedirect (Thread[Execution worker Thread 2,5,main]) started.

> Task :smoothplay:createDebugAndroidTestApkListingFileRedirect UP-TO-DATE
Caching disabled for task ':smoothplay:createDebugAndroidTestApkListingFileRedirect' because:
  Build cache is disabled
  Caching has been disabled for the task
Skipping task ':smoothplay:createDebugAndroidTestApkListingFileRedirect' as it is up-to-date.
Resolve mutations for :smoothplay:connectedDebugAndroidTest (Thread[Execution worker Thread 3,5,main]) started.
:smoothplay:connectedDebugAndroidTest (Thread[Execution worker Thread 3,5,main]) started.
[DeviceMonitor]: Connected to adb for device monitoring
This JVM does not support getting OS memory, so no OS memory status updates will be broadcast

> Task :smoothplay:connectedDebugAndroidTest
Deleting stale output file: /home/runner/work/mpvRx/mpvRx/smoothplay/build/reports/androidTests/connected/debug
Deleting stale output file: /home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/code_coverage/debugAndroidTest/connected
Deleting stale output file: /home/runner/work/mpvRx/mpvRx/smoothplay/build/intermediates/android_test_results/debug/connectedDebugAndroidTest
Deleting stale output file: /home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/androidTest-results/connected/debug
Deleting stale output file: /home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/connected_android_test_additional_output/debugAndroidTest/connected
Caching disabled for task ':smoothplay:connectedDebugAndroidTest' because:
  Build cache is disabled
  Caching has been disabled for the task
Task ':smoothplay:connectedDebugAndroidTest' is not up-to-date because:
  Task.upToDateWhen is false.
emulator-5554 with id smoothplay-test is not a Gradle Managed Device
Starting process 'Gradle Worker Daemon 1'. Working directory: /home/runner/.gradle/workers Command: /usr/lib/jvm/temurin-17-jdk-amd64/bin/java -Dandroid-test.aapt2-path=/usr/local/lib/android/sdk/build-tools/37.0.0/aapt -Dandroid-test.adb-path=/usr/local/lib/android/sdk/platform-tools/adb -Dandroid-test.additional-test-output-dir-on-device=/sdcard/Android/media/app.smoothplay/additional_test_output -Dandroid-test.additional-test-output-dir-on-host[emulator-5554]=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/connected_android_test_additional_output/debugAndroidTest/connected/smoothplay-test(AVD) - 10 -Dandroid-test.animations-disabled=false -Dandroid-test.coverage-dir-on-host[emulator-5554]=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/code_coverage/debugAndroidTest/connected/smoothplay-test(AVD) - 10 -Dandroid-test.device-id[emulator-5554]=emulator-5554 -Dandroid-test.device-serials=emulator-5554 -Dandroid-test.force-aot-compilation=false -Dandroid-test.install-timeout-ms[emulator-5554]=0 -Dandroid-test.instrument-in-pcc=false -Dandroid-test.instrumentation-runner-class=androidx.test.runner.AndroidJUnitRunner -Dandroid-test.instrumentation-target-package-id=app.smoothplay -Dandroid-test.is-test-coverage-enabled=false -Dandroid-test.results-dir[emulator-5554]=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/androidTest-results/connected/debug/smoothplay-test(AVD) - 10 -Dandroid-test.test-apks[emulator-5554]=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/apk/androidTest/debug/smoothplay-debug-androidTest.apk -Dandroid-test.test-package-id=app.smoothplay.test -Dandroid-test.tested-apks[emulator-5554]=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/apk/debug/smoothplay-x86_64-debug.apk -Dandroid-test.uninstall-after-tests=true -Dandroid-test.use-test-storage-service=false -Dcom.android.junit.engine.results.dir=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/androidTest-results/connected/debug -Dcom.android.junit.engine.tested.application.id=app.smoothplay @/home/runner/.gradle/.tmp/gradle-worker-classpath12978450866761052702txt -Xmx512m -Dfile.encoding=UTF-8 -Duser.country -Duser.language=en -Duser.variant worker.org.gradle.process.internal.worker.GradleWorkerMain 'Gradle Worker Daemon 1'
Successfully started process 'Gradle Worker Daemon 1'
Started Gradle worker daemon (0.327 secs) with fork options DaemonForkOptions{executable=/usr/lib/jvm/temurin-17-jdk-amd64/bin/java, minHeapSize=null, maxHeapSize=null, jvmArgs=[], keepAliveMode=SESSION}.
Running tests on devices: smoothplay-test(AVD) - 10
Loaded LauncherSessionListener instances: []
Discovered TestEngines:
- android-test-engine (version: DEVELOPMENT, location: jar:file:/home/runner/.gradle/caches/modules-2/files-2.1/com.android.tools.androidtest/android-test-engine/9.6.0-alpha08/1b4d337ef70f9f5ca2e6548eda10256e8b3250c9/android-test-engine-9.6.0-alpha08.jar!/com/android/tools/androidtest/testengine/AndroidTestEngine.class)
Loaded PostDiscoveryFilter instances: []
Loaded LauncherDiscoveryListener instances: []
Using ForkJoinPool with parallelism of 4

Configuring AndroidAdditionalTestOutputCollector: hostDir=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/connected_android_test_additional_output/debugAndroidTest/connected/smoothplay-test(AVD) - 10, deviceDir=/sdcard/Android/media/app.smoothplay/additional_test_output, testedApplicationId=app.smoothplay, useTestStorage=false
Installing with command: adb install -t --user 0 /home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/apk/debug/smoothplay-x86_64-debug.apk
Installing with command: adb install -t -g --user 0 /home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/apk/androidTest/debug/smoothplay-debug-androidTest.apk
Preparing additional test output collector. hostDir=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/connected_android_test_additional_output/debugAndroidTest/connected/smoothplay-test(AVD) - 10, deviceDir=/sdcard/Android/media/app.smoothplay/additional_test_output (effective: /sdcard/Android/media/app.smoothplay/additional_test_output)
Preparing code coverage collector. hostDir=/home/runner/work/mpvRx/mpvRx/smoothplay/build/outputs/code_coverage/debugAndroidTest/connected/smoothplay-test(AVD) - 10/coverage_data, singleFile=null, dir=null
Running instrumentation: /usr/local/lib/android/sdk/platform-tools/adb -s emulator-5554 shell "am instrument -r -w -e additionalTestOutputDir /sdcard/Android/media/app.smoothplay/additional_test_output app.smoothplay.test/androidx.test.runner.AndroidJUnitRunner"
Starting 3 tests on smoothplay-test(AVD) - 10

app.smoothplay.NavigationSmokeTest > mainShowsAllVideosFolder_andOpensVideoList[smoothplay-test(AVD) - 10] [32mSUCCESS [0m

app.smoothplay.NavigationSmokeTest > settingsToggle_persists[smoothplay-test(AVD) - 10] [32mSUCCESS [0m
smoothplay-test(AVD) - 10 Tests 2/3 completed. (0 skipped) (0 failed)
Instrumentation attempt 2 failed
```

## Test result XML
```xml
```

# Emulator test diagnostics

Run: https://github.com/har638/mpvRx/actions/runs/52091084678
Commit: 36339b16234046917bdce383364bd58241c48db7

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
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
/buildbot/src/googleplex-android/emu-37-3-release/hardware/google/gfxstream/host/gl/glestranslator/gles_v2/gles_v30_imp.cpp:internal_glFenceSync:465 error invalid GLESv2 context version
ERROR        | Failed to create EGL fence sync: 12288
INFO         | Boot completed in 33002 ms
INFO         | Increasing screen off timeout, logcat buffer size to 2M.
ERROR        | Unable to connect to adb daemon on port: 5037
WARNING      | adb command '/usr/local/lib/android/sdk/platform-tools/adb -s emulator-5554 shell settings put system screen_off_timeout 2147483647 ' failed: '* daemon not running; starting now at tcp:5037
* daemon started successfully
adb: device offline'
INFO         | Wait for emulator (pid 2521) 20 seconds to shutdown gracefully before kill;you can set environment variable ANDROID_EMULATOR_WAIT_TIME_BEFORE_KILL(in seconds) to change the default value (20 seconds)

USER_INFO    | Snapshots have been disabled by the user, save request is ignored.
INFO         | Saving snapshot 'default_boot' took 0 ms
```

## boot-wait log (errors + tail)
```
...tail...
timeout: failed to execute process: No such file or directory (os error 2)
attempt 1: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 2: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 3: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 4: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 5: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 6: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 7: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 8: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 9: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 10: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 11: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 12: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 13: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 14: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 15: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 15: restarting adb server
attempt 16: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 17: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 18: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 19: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 20: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 21: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 22: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 23: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 24: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 25: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 26: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 27: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 28: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 29: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 30: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 31: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 32: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 33: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 34: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 35: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 36: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 37: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 38: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 39: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
attempt 40: devices=[timeout: failed to execute process: No such file or directory (os error 2);] sys.boot_completed=[]
```

## gradle log (errors + tail)
```
...tail...
(no gradle log captured)
```

## Test result XML
```xml
```

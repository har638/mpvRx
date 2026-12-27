# libmpv's JNI bridge resolves these by name at runtime; never mangle them.
-keep class is.xyz.mpv.** { *; }
-dontwarn org.xmlpull.v1.**

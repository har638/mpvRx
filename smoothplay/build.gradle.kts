import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  alias(libs.plugins.android.application)
}

android {
  namespace = "app.smoothplay"
  compileSdk {
    version =
      release(37) {
        minorApiLevel = 2
      }
  }

  defaultConfig {
    applicationId = "app.smoothplay"
    minSdk = 26
    targetSdk = 34
    versionCode = 1
    versionName = "1.0"
  }

  buildTypes {
    release {
      isMinifyEnabled = true
      isShrinkResources = true
      proguardFiles(
        getDefaultProguardFile("proguard-android-optimize.txt"),
        "proguard-rules.pro",
      )
    }
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }

  // Single target device class (arm64-v8a): ship one lean APK.
  splits {
    abi {
      isEnable = true
      reset()
      include("arm64-v8a")
      isUniversalApk = false
    }
  }
}

kotlin {
  compilerOptions {
    jvmTarget.set(JvmTarget.JVM_17)
  }
}

dependencies {
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.appcompat)
  implementation("androidx.recyclerview:recyclerview:1.3.2")
  // Same prebuilt libmpv engine as mpvRx Lite (OpenGL, no Vulkan), linked as an AAR.
  implementation(variantOf(libs.mpvlib.no.vulkan) { artifactType("aar") })
  testImplementation("junit:junit:4.13.2")
}

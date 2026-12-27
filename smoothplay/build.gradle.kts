import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
  alias(libs.plugins.android.application)
}

// Emulator CI builds a debug APK that also carries x86_64 so connected tests
// can run on x86_64 emulators. Release always ships arm64-v8a only.
val emulatorBuild = providers.gradleProperty("emulatorAbi").orNull.toBoolean()

android {
  namespace = "app.smoothplay"
  ndkVersion = "27.2.12479018"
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
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
      if (emulatorBuild) {
        include("arm64-v8a", "x86_64")
      } else {
        include("arm64-v8a")
      }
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
  androidTestImplementation("androidx.test.ext:junit:1.2.1")
  androidTestImplementation("androidx.test:runner:1.6.2")
  androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}

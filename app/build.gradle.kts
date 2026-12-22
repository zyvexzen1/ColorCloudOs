plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.colorcloud.os"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.colorcloud.os"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}

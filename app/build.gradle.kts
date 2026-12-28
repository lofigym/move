plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.move.bodyweight"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.move.bodyweight"
        minSdk = 23
        targetSdk = 34
        versionCode = 13
        versionName = "1.9.6"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.cameradermtect"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.cameradermtect"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

        implementation ("androidx.camera:camera-camera2:1.3.0")
        implementation ("androidx.camera:camera-lifecycle:1.3.0")
        implementation ("androidx.camera:camera-view:1.3.0")
        implementation ("androidx.core:core-ktx:1.10.1")
        implementation ("androidx.activity:activity-compose:1.7.2")
        implementation ("androidx.compose.ui:ui:1.5.0")
        implementation ("androidx.compose.material3:material3:1.1.0")
        implementation ("androidx.lifecycle:lifecycle-runtime-ktx:2.6.1")
        implementation ("androidx.exifinterface:exifinterface:1.3.7")
        implementation ("io.coil-kt:coil-compose:2.4.0")
        implementation ("androidx.compose.ui:ui-viewbinding:<latest-version>")



}
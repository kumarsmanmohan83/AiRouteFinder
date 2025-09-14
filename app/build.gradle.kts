plugins {
    id("com.android.application")
    id("com.google.gms.google-services")
    id("com.google.firebase.firebase-perf")
    id("com.google.firebase.crashlytics")
    id("org.jetbrains.kotlin.android")
    id("kotlin-parcelize")
    id("org.jetbrains.kotlin.plugin.compose") version "2.1.0"
    id("org.jetbrains.kotlin.plugin.serialization") version "2.1.0"
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.careercraft"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.careercraft"
        minSdk = 24
        targetSdk = 36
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
        viewBinding = true
    }
}

dependencies {
// Android Core Libraries
    implementation(libs.androidx.appcompat)
    implementation(libs.google.material)
    implementation(libs.androidx.cardview)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.google.play.app.update)
    implementation(libs.google.flexbox)
    implementation(libs.androidx.security.crypto)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.compose.foundation)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Room Components (using bundle and individual dependencies)
    implementation(libs.bundles.room)
    ksp(libs.androidx.room.compiler)
    testImplementation(libs.androidx.room.testing)

    // Image Upload Libraries (using bundle)
    implementation(libs.bundles.image.upload)

    // Networking Libraries (using bundle)
    implementation(libs.bundles.networking)

    // RxJava Libraries (using bundle)
    implementation(libs.bundles.rxjava)

    // Image Libraries (using bundle)
    implementation(libs.bundles.images)

    // Google Play Services (using bundle)
    implementation(libs.bundles.google.play.services)

    // Firebase (using bundle)
    implementation(libs.bundles.firebase)

    // UI & Animation Libraries (using bundle)
    implementation(libs.bundles.ui.animation)

    // Image Processing & Cropping (using bundle)
    implementation(libs.bundles.image.processing)

    // Utility Libraries (using bundle)
    implementation(libs.bundles.utilities)
    implementation(libs.androidx.legacy.support.v4)
    implementation(libs.lifecycle.extensions)
    implementation(libs.kotlin.stdlib.jdk7)

    // Security & Authentication (using bundle)
    implementation(libs.bundles.security.auth)

    // Charts
    implementation(libs.mp.android.chart)

    // Permissions
    implementation(libs.permissions.dispatcher)
    ksp(libs.permissions.dispatcher.processor)

    // Testing (using bundle)
    testImplementation(libs.bundles.testing)

    // PDF & File Management (using bundle)
    implementation(libs.bundles.pdf.file.management)

    // Firebase BOM & Additional Services
    implementation(platform(libs.firebase.bom))
    implementation(libs.bundles.firebase.additional)

    // Work Manager
    implementation(libs.androidx.work.runtime)

    // Lifecycle Components (using bundle + individual)
    implementation(libs.bundles.lifecycle.advanced)
    ksp(libs.lifecycle.compiler)

    // Date & Time Picker
    implementation(libs.material.datetimepicker)

    // GIF Support
    implementation(libs.android.gif.drawable)

    // QR Code & Barcode Scanning (using bundle)
    implementation(libs.bundles.qr.barcode.scanning)

    // Camera (using bundle)
    implementation(libs.bundles.camera)

    // Cryptography & Security (using bundle)
    implementation(libs.bundles.cryptography.security)

    // Browser & Custom Tabs
    implementation(libs.androidx.browser)

    // Coroutines (using bundle)
    implementation(libs.bundles.coroutines)


    // JSON & Serialization (using bundle)
    implementation(libs.bundles.json.serialization)

    // Kotlin Reflection
    implementation(libs.kotlin.reflect)

    // JWT Libraries (using bundle)
    implementation(libs.bundles.jwt)

    // Event Bus
    implementation(libs.eventbus)

    // Logging
    implementation(libs.timber)

    // UI Effects
    implementation(libs.realtimeblurview)
    implementation(libs.squircleview)

    // Compose Framework
    implementation(libs.androidx.compose.runtime)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.bundles.compose.ui)
    implementation(libs.androidx.constraintlayout.compose)

    // Compose Lifecycle & Paging (using bundles)
    implementation(libs.bundles.compose.lifecycle)
    implementation(libs.bundles.compose.paging)

    // Compose Image Loading (using bundle)
    implementation(libs.bundles.compose.image)

    // Compose UI Components (using bundle)
    implementation(libs.bundles.compose.components)

    //Compose Navigation
    implementation(libs.bundles.compose.navigation)

    //Kotlin Serialization
    implementation(libs.bundles.serialization)

    implementation(libs.bundles.maps.utils)
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    implementation(libs.androidx.credentials)
    implementation(libs.googleid)

    //google places
    implementation(libs.places)

    implementation(libs.maps.compose)


}
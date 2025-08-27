// Top-level build file where you can add configuration options common to all sub-projects/modules.

buildscript {
    repositories {
        google()
        mavenCentral()
        maven(url = "https://jitpack.io")
    }
    dependencies {
        classpath(libs.gradle)
        classpath(libs.kotlin.gradle.plugin)
        classpath(libs.google.services)
        classpath(libs.perf.plugin)
        classpath(libs.firebase.crashlytics.gradle)
    }
}

plugins {
    id ("com.google.dagger.hilt.android") version "2.56.1" apply false
    id ("com.google.devtools.ksp") version "2.0.0-1.0.24"
}

allprojects {
    repositories {
        google()
        mavenCentral()
        maven(url = "https://jitpack.io")
        maven(url = "https://maven.google.com/")
        maven(url = "https://pkgs.dev.azure.com/MicrosoftDeviceSDK/DuoSDK-Public/_packaging/Duo-SDK-Feed/maven/v1")
        maven(url = "https://maven.aliyun.com/repository/jcenter")
        maven {
            credentials {
                username = System.getenv("LIVENESS_SDK_USER_NAME") ?: ""
                password = System.getenv("LIVENESS_SDK_PASSWORD") ?: ""
            }
            authentication {
                create<BasicAuthentication>("basic")
            }
            url = uri("https://app.karza.in/package-registry/android/releases/")
        }
    }
}
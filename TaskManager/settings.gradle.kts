pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }

    plugins {
        id("org.jetbrains.kotlin.kapt") version "2.0.21"
        id("com.google.gms.google-services") version "4.4.2"
        id("com.google.dagger.hilt.android") version "2.57.2"
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TaskManager"
include(":app")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }

    plugins {
        // Android plugin
        id("com.android.application") version "8.2.2" apply false

        // Kotlin plugin
        id("org.jetbrains.kotlin.android") version "2.0.0" apply false

        // Compose Compiler plugin (required for Kotlin 2.0)
        id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ThreeTab"
include(":app")

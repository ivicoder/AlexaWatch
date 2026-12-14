pluginManagement {
    repositories {
        google()
        // Google-hosted mirror reduces transient Maven Central rate-limit failures in CI.
        maven {
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // Keep a mirror available before Maven Central as a fallback source.
        maven {
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        mavenCentral()
    }
}

rootProject.name = "AlexaWatch"
include(":app", ":wear", ":core")

pluginManagement {
    includeBuild("build-logic")

    repositories {
        gradlePluginPortal()
        google()
        mavenLocal()
    }
}

dependencyResolutionManagement {
    @Suppress("UnstableApiUsage")
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)

    @Suppress("UnstableApiUsage")
    repositories {
        google()
        if (providers.environmentVariable("GITHUB_ACTIONS").orNull == "true") {
            // Hosted runners repeatedly hit Maven Central's rate limit for this large test artifact.
            maven("https://maven-central.storage-download.googleapis.com/maven2/") {
                content {
                    includeModule("org.robolectric", "nativeruntime-dist-compat")
                }
            }
        }
        mavenCentral()
        mavenLocal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "auto-dagger"

include(":android")
include(":android:api")
include(":android:testing")
include(":compiler")
include(":compiler:common")
include(":core")
include(":tests")
include(":third-party:androidx:room")
include(":third-party:androidx:viewmodel")
include(":third-party:ktorfit")
include(":third-party:retrofit")
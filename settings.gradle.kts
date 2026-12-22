pluginManagement {
    repositories {
        // First and exclusive, so Microcord artifacts are never looked up elsewhere.
        exclusiveContent {
            forRepository { maven("https://raw.git.hoodnet.work/microcord/microcord/maven") }
            filter { includeGroupByRegex("dev\\.mantikafasi.*") }
        }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    plugins {
        id("com.android.application") version "9.2.1"
        id("dev.mantikafasi.manticord.plugin") version "1.0.0"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // First and exclusive, so Microcord artifacts are never looked up elsewhere.
        exclusiveContent {
            forRepository { maven("https://raw.git.hoodnet.work/microcord/microcord/maven") }
            filter { includeGroupByRegex("dev\\.mantikafasi.*") }
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "equicord-microcord"
include(":clearurls", ":unindent", ":writeuppercase", ":textreplace", ":sendtimestamps", ":talkinreverse", ":silentmessage", ":polishwording", ":copyuserurls", ":viewraw")

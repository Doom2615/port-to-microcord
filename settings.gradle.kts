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
include(
    ":atsomeone",
    ":basedecoder",
    ":bettertimemention",
    ":blockkeywords",
    ":charactercounter",
    ":clearurls",
    ":copyfilecontents",
    ":copyprofilecolors",
    ":copyusermention",
    ":copyuserurls",
    ":customcommands",
    ":customrpc",
    ":customtimestamps",
    ":customusercolors",
    ":downloadattachments",
    ":exportmessages",
    ":friendshipranks",
    ":googlethat",
    ":ingtoninator",
    ":inrole",
    ":irccolors",
    ":jumpto",
    ":keywordnotify",
    ":messagecolors",
    ":messagelatency",
    ":messagenotifier",
    ":morecommands",
    ":moreusertags",
    ":moyai",
    ":mutualgroupdms",
    ":noreplymention",
    ":normalizemessagelinks",
    ":permissionsviewer",
    ":pinicon",
    ":platformindicators",
    ":polishwording",
    ":relationshipnotifier",
    ":replacegooglesearch",
    ":reverseimagesearch",
    ":sendtimestamps",
    ":serverinfo",
    ":showmeyourname",
    ":showrolesinchat",
    ":showtimeoutduration",
    ":signature",
    ":silentmessage",
    ":talkinreverse",
    ":textreplace",
    ":timezones",
    ":toneindicators",
    ":unindent",
    ":unitconverter",
    ":urlhighlighter",
    ":uservoiceshow",
    ":vcnarrator",
    ":viewicons",
    ":viewraw",
    ":writeuppercase",
    ":zippreview",
)

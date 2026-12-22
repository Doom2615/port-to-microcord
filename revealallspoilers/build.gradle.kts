plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.revealallspoilers")
    entrypoint.set("dev.doom2615.equicord.revealallspoilers.RevealAllSpoilersPlugin")
    description.set("Reveals every spoiler of a message or of the open channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RevealAllSpoilers"

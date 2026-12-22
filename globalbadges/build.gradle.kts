plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.globalbadges")
    entrypoint.set("dev.doom2615.equicord.globalbadges.GlobalBadgesPlugin")
    description.set("Shows badges from other client mods on profiles")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GlobalBadges"

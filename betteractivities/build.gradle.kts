plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.betteractivities")
    entrypoint.set("dev.doom2615.equicord.betteractivities.BetterActivitiesPlugin")
    description.set("Shows every activity of a person on their profile")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterActivities"

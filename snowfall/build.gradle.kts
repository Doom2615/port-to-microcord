plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.snowfall")
    entrypoint.set("dev.doom2615.equicord.snowfall.SnowfallPlugin")
    description.set("Lets it snow over the app")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Snowfall"

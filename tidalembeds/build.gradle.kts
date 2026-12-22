plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.tidalembeds")
    entrypoint.set("dev.doom2615.equicord.tidalembeds.TidalEmbedsPlugin")
    description.set("Plays TIDAL links from a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "TidalEmbeds"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.replacegooglesearch")
    entrypoint.set("dev.doom2615.equicord.replacegooglesearch.ReplaceGoogleSearchPlugin")
    description.set("Searches the web for a message with your engine")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ReplaceGoogleSearch"

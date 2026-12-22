plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.clearurls")
    entrypoint.set("dev.doom2615.equicord.clearurls.ClearUrlsPlugin")
    description.set("Removes tracking parameters from links you send")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ClearUrls"

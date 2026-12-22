plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.copystatusurls")
    entrypoint.set("dev.doom2615.equicord.copystatusurls.CopyStatusUrlsPlugin")
    description.set("Copies the link in someone's custom status")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CopyStatusUrls"

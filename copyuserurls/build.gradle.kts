plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.copyuserurls")
    entrypoint.set("dev.doom2615.equicord.copyuserurls.CopyUserUrlsPlugin")
    description.set("Adds Copy User URL to the user menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CopyUserUrls"

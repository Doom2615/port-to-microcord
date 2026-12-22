plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.usrbg")
    entrypoint.set("dev.doom2615.equicord.usrbg.UsrbgPlugin")
    description.set("Shows custom profile banners from USRBG")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "USRBG"

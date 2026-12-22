plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.bannerseverywhere")
    entrypoint.set("dev.doom2615.equicord.bannerseverywhere.BannersEverywherePlugin")
    description.set("Shows profile banners behind names in the member list")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BannersEverywhere"

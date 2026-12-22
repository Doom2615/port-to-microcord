plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.fontloader")
    entrypoint.set("dev.doom2615.equicord.fontloader.FontLoaderPlugin")
    description.set("Uses any Google Font in the app")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FontLoader"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.richmagnetlinks")
    entrypoint.set("dev.doom2615.equicord.richmagnetlinks.RichMagnetLinksPlugin")
    description.set("Shows magnet links by name and makes them open your torrent app")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RichMagnetLinks"

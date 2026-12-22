plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.gifmaker")
    entrypoint.set("dev.doom2615.equicord.gifmaker.GifMakerPlugin")
    description.set("Puts a caption on a picture from a message and sends it as a GIF")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GifMaker"

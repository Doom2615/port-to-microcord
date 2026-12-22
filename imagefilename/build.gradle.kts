plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.imagefilename")
    entrypoint.set("dev.doom2615.equicord.imagefilename.ImageFilenamePlugin")
    description.set("Shows the file names of images under a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ImageFilename"

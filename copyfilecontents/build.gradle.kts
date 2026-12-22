plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.copyfilecontents")
    entrypoint.set("dev.doom2615.equicord.copyfilecontents.CopyFileContentsPlugin")
    description.set("Copies the text of a text attachment")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CopyFileContents"

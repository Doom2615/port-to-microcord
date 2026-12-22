plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.zippreview")
    entrypoint.set("dev.doom2615.equicord.zippreview.ZipPreviewPlugin")
    description.set("Lists the files inside a zip attachment")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ZipPreview"

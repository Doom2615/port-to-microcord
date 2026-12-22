plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.biggerstreampreview")
    entrypoint.set("dev.doom2615.equicord.biggerstreampreview.BiggerStreamPreviewPlugin")
    description.set("Opens the preview of someone's stream full size")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BiggerStreamPreview"

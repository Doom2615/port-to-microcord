plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.previewmessage")
    entrypoint.set("dev.doom2615.equicord.previewmessage.PreviewMessagePlugin")
    description.set("Shows how your message will look before you send it")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PreviewMessage"

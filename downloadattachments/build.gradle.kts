plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.downloadattachments")
    entrypoint.set("dev.doom2615.equicord.downloadattachments.DownloadAttachmentsPlugin")
    description.set("Downloads every attachment of a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "DownloadAttachments"

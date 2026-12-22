plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.fileupload")
    entrypoint.set("dev.doom2615.equicord.fileupload.FileUploadPlugin")
    description.set("Uploads a message's files to your own file host and copies the links")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FileUpload"

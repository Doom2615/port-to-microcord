plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.exportmessages")
    entrypoint.set("dev.doom2615.equicord.exportmessages.ExportMessagesPlugin")
    description.set("Saves a message as a text file in Downloads")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ExportMessages"

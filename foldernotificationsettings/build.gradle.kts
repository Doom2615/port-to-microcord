plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.foldernotificationsettings")
    entrypoint.set("dev.doom2615.equicord.foldernotificationsettings.FolderNotificationSettingsPlugin")
    description.set("Mutes, unmutes or reads every server in a folder")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FolderNotificationSettings"

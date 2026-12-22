plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.permissionsviewer")
    entrypoint.set("dev.doom2615.equicord.permissionsviewer.PermissionsViewerPlugin")
    description.set("Shows the permissions of members and server roles")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PermissionsViewer"

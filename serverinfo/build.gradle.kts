plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.serverinfo")
    entrypoint.set("dev.doom2615.equicord.serverinfo.ServerInfoPlugin")
    description.set("Adds Server Info to the server menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ServerInfo"

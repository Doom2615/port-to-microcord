plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.accountpanelserverprofile")
    entrypoint.set("dev.doom2615.equicord.accountpanelserverprofile.AccountPanelServerProfilePlugin")
    description.set("Opens your profile for a server from its menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AccountPanelServerProfile"

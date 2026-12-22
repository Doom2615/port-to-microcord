plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.bypassstatus")
    entrypoint.set("dev.doom2615.equicord.bypassstatus.BypassStatusPlugin")
    description.set("Still tells you about chosen people and channels while you are in Do Not Disturb")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BypassStatus"

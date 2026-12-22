plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.sendtimestamps")
    entrypoint.set("dev.doom2615.equicord.sendtimestamps.SendTimestampsPlugin")
    description.set("Turns `HH:MM` in your messages into Discord timestamps")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SendTimestamps"

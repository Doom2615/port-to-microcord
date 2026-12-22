plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.silentmessage")
    entrypoint.set("dev.doom2615.equicord.silentmessage.SilentMessagePlugin")
    description.set("Adds a button that sends the next message silently")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SilentMessage"

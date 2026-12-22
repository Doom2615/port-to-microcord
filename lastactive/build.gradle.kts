plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.lastactive")
    entrypoint.set("dev.doom2615.equicord.lastactive.LastActivePlugin")
    description.set("Jumps to someone's last message in a channel or server")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "LastActive"

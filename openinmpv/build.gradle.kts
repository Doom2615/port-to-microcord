plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.openinmpv")
    entrypoint.set("dev.doom2615.equicord.openinmpv.OpenInMpvPlugin")
    description.set("Opens videos and audio of a message in mpv")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "OpenInMpv"

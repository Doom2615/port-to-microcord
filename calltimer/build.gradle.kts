plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.calltimer")
    entrypoint.set("dev.doom2615.equicord.calltimer.CallTimerPlugin")
    description.set("Shows how long people have been in a voice channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CallTimer"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.moyai")
    entrypoint.set("dev.doom2615.equicord.moyai.MoyaiPlugin")
    description.set("Plays a sound when a moyai is sent in the open channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Moyai"

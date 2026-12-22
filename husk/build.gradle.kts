plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.husk")
    entrypoint.set("dev.doom2615.equicord.husk.HuskPlugin")
    description.set("Adds a button that reacts to the last message with your emoji")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Husk"

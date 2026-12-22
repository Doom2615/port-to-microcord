plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.keyboardsounds")
    entrypoint.set("dev.doom2615.equicord.keyboardsounds.KeyboardSoundsPlugin")
    description.set("Plays a click for every key you type")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "KeyboardSounds"

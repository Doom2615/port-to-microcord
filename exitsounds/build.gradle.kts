plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.exitsounds")
    entrypoint.set("dev.doom2615.equicord.exitsounds.ExitSoundsPlugin")
    description.set("Plays a soundboard sound when you leave voice")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ExitSounds"

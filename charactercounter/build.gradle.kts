plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.charactercounter")
    entrypoint.set("dev.doom2615.equicord.charactercounter.CharacterCounterPlugin")
    description.set("Counts characters while you type a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CharacterCounter"

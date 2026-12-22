plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.randomvoice")
    entrypoint.set("dev.doom2615.equicord.randomvoice.RandomVoicePlugin")
    description.set("Adds a header button that joins a random voice channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RandomVoice"

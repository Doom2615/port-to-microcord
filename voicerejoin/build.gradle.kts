plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.voicerejoin")
    entrypoint.set("dev.doom2615.equicord.voicerejoin.VoiceRejoinPlugin")
    description.set("Rejoins your last voice channel after a restart")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VoiceRejoin"

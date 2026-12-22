plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.voicestats")
    entrypoint.set("dev.doom2615.equicord.voicestats.VoiceStatsPlugin")
    description.set("Shows how long you have been in voice with someone on their profile")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VoiceStats"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.voicejoinmessages")
    entrypoint.set("dev.doom2615.equicord.voicejoinmessages.VoiceJoinMessagesPlugin")
    description.set("Tells you when a friend joins a voice channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VoiceJoinMessages"

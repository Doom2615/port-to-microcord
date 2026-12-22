plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.voicechatutilities")
    entrypoint.set("dev.doom2615.equicord.voicechatutilities.VoiceChatUtilitiesPlugin")
    description.set("Moves, mutes, deafens or disconnects everyone in a voice channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VoiceChatUtilities"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.voicechannellog")
    entrypoint.set("dev.doom2615.equicord.voicechannellog.VoiceChannelLogPlugin")
    description.set("Logs who joins, leaves and moves between voice channels")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VoiceChannelLog"

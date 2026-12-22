plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.voicechatdoubleclick")
    entrypoint.set("dev.doom2615.equicord.voicechatdoubleclick.VoiceChatDoubleClickPlugin")
    description.set("Joins voice channels on a double tap instead of a single one")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VoiceChatDoubleClick"

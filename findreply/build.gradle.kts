plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.findreply")
    entrypoint.set("dev.doom2615.equicord.findreply.FindReplyPlugin")
    description.set("Jumps to the first reply to a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FindReply"

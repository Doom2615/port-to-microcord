plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.repeatmessages")
    entrypoint.set("dev.doom2615.equicord.repeatmessages.RepeatMessagesPlugin")
    description.set("Adds Repeat to the message menu to send a message again")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RepeatMessages"

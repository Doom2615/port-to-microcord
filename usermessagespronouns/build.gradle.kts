plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.usermessagespronouns")
    entrypoint.set("dev.doom2615.equicord.usermessagespronouns.UserMessagesPronounsPlugin")
    description.set("Shows pronouns next to names in chat")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UserMessagesPronouns"

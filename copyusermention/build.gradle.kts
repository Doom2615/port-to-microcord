plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.copyusermention")
    entrypoint.set("dev.doom2615.equicord.copyusermention.CopyUserMentionPlugin")
    description.set("Adds Copy User Mention to the user menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CopyUserMention"

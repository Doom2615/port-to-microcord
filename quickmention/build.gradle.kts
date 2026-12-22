plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.quickmention")
    entrypoint.set("dev.doom2615.equicord.quickmention.QuickMentionPlugin")
    description.set("Mentions the author of a message from its menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "QuickMention"

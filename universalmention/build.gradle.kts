plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.universalmention")
    entrypoint.set("dev.doom2615.equicord.universalmention.UniversalMentionPlugin")
    description.set("Puts a mention of any user ID in your message")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UniversalMention"

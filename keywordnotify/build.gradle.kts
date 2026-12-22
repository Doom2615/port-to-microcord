plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.keywordnotify")
    entrypoint.set("dev.doom2615.equicord.keywordnotify.KeywordNotifyPlugin")
    description.set("Tells you when a message contains your keywords")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "KeywordNotify"

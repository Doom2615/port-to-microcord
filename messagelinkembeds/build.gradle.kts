plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.messagelinkembeds")
    entrypoint.set("dev.doom2615.equicord.messagelinkembeds.MessageLinkEmbedsPlugin")
    description.set("Shows what a linked message says")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MessageLinkEmbeds"

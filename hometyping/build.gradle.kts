plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.hometyping")
    entrypoint.set("dev.doom2615.equicord.hometyping.HomeTypingPlugin")
    description.set("Shows when someone is typing in your direct messages")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "HomeTyping"

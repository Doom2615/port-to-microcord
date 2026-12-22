plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.messagenotifier")
    entrypoint.set("dev.doom2615.equicord.messagenotifier.MessageNotifierPlugin")
    description.set("Shows a notice when chosen people send a message")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MessageNotifier"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.messagefetchtimer")
    entrypoint.set("dev.doom2615.equicord.messagefetchtimer.MessageFetchTimerPlugin")
    description.set("Shows how long the messages of a channel took to load")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MessageFetchTimer"

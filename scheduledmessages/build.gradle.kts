plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.scheduledmessages")
    entrypoint.set("dev.doom2615.equicord.scheduledmessages.ScheduledMessagesPlugin")
    description.set("Sends a message later")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ScheduledMessages"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.messagelatency")
    entrypoint.set("dev.doom2615.equicord.messagelatency.MessageLatencyPlugin")
    description.set("Marks messages that were slow to send")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MessageLatency"

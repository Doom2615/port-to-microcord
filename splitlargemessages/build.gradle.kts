plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.splitlargemessages")
    entrypoint.set("dev.doom2615.equicord.splitlargemessages.SplitLargeMessagesPlugin")
    description.set("Splits text over the limit into several messages")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SplitLargeMessages"

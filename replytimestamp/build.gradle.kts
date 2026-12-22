plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.replytimestamp")
    entrypoint.set("dev.doom2615.equicord.replytimestamp.ReplyTimestampPlugin")
    description.set("Shows when the message you see in a reply was sent")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ReplyTimestamp"

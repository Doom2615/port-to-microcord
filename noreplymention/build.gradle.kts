plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.noreplymention")
    entrypoint.set("dev.doom2615.equicord.noreplymention.NoReplyMentionPlugin")
    description.set("Stops your replies from pinging the person you answer")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NoReplyMention"

plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.uservoiceshow")
    entrypoint.set("dev.doom2615.equicord.uservoiceshow.UserVoiceShowPlugin")
    description.set("Shows the voice channel a user is in on their profile")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UserVoiceShow"

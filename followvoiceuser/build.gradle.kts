plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.followvoiceuser")
    entrypoint.set("dev.doom2615.equicord.followvoiceuser.FollowVoiceUserPlugin")
    description.set("Joins the voice channel of a person you follow")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FollowVoiceUser"

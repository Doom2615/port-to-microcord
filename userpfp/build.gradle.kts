plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.userpfp")
    entrypoint.set("dev.doom2615.equicord.userpfp.UserPfpPlugin")
    description.set("Shows custom avatars from UserPFP, or pictures you choose")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UserPFP"

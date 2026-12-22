plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.invitedefaults")
    entrypoint.set("dev.doom2615.equicord.invitedefaults.InviteDefaultsPlugin")
    description.set("Sets how long new invites last and how often they work")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "InviteDefaults"

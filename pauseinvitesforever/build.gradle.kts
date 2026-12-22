plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.pauseinvitesforever")
    entrypoint.set("dev.doom2615.equicord.pauseinvitesforever.PauseInvitesForeverPlugin")
    description.set("Pauses the invites of a server with no end date")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PauseInvitesForever"

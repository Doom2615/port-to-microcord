plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.betterinvites")
    entrypoint.set("dev.doom2615.equicord.betterinvites.BetterInvitesPlugin")
    description.set("Shows when an invite ends, who made it and what the server is like")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterInvites"

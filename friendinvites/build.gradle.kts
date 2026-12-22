plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.friendinvites")
    entrypoint.set("dev.doom2615.equicord.friendinvites.FriendInvitesPlugin")
    description.set("Makes, lists and revokes friend invite links")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FriendInvites"

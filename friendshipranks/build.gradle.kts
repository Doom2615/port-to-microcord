plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.friendshipranks")
    entrypoint.set("dev.doom2615.equicord.friendshipranks.FriendshipRanksPlugin")
    description.set("Shows how long you have been friends next to their messages")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FriendshipRanks"

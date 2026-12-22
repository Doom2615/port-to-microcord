plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.sortfriends")
    entrypoint.set("dev.doom2615.equicord.sortfriends.SortFriendsPlugin")
    description.set("Lists friend requests by the day they arrived")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "SortFriends"

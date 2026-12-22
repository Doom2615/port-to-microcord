plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.unreadcountbadge")
    entrypoint.set("dev.doom2615.equicord.unreadcountbadge.UnreadCountBadgePlugin")
    description.set("Shows how many unread messages a channel has")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UnreadCountBadge"

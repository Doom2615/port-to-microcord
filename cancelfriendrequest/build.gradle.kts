plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.cancelfriendrequest")
    entrypoint.set("dev.doom2615.equicord.cancelfriendrequest.CancelFriendRequestPlugin")
    description.set("Cancels a friend request you sent, from the user's menu")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CancelFriendRequest"

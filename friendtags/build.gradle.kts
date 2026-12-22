plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.friendtags")
    entrypoint.set("dev.doom2615.equicord.friendtags.FriendTagsPlugin")
    description.set("Tags friends and finds them by tag")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FriendTags"

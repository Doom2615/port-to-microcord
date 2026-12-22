plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.moreusertags")
    entrypoint.set("dev.doom2615.equicord.moreusertags.MoreUserTagsPlugin")
    description.set("Tags owners, admins, moderators and webhooks in chat")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "MoreUserTags"

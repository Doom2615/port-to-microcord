plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.betterblockedusers")
    entrypoint.set("dev.doom2615.equicord.betterblockedusers.BetterBlockedUsersPlugin")
    description.set("Lets you search the people you blocked or ignored")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterBlockedUsers"

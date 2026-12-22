plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showmeyourname")
    entrypoint.set("dev.doom2615.equicord.showmeyourname.ShowMeYourNamePlugin")
    description.set("Shows usernames next to nicknames in chat")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowMeYourName"

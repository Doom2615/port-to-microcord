plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showrolesinchat")
    entrypoint.set("dev.doom2615.equicord.showrolesinchat.ShowRolesInChatPlugin")
    description.set("Shows the highest role next to names in chat")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowRolesInChat"

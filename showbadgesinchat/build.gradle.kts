plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.showbadgesinchat")
    entrypoint.set("dev.doom2615.equicord.showbadgesinchat.ShowBadgesInChatPlugin")
    description.set("Shows the profile badges of authors next to their names")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ShowBadgesInChat"

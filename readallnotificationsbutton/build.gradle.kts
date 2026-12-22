plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.readallnotificationsbutton")
    entrypoint.set("dev.doom2615.equicord.readallnotificationsbutton.ReadAllNotificationsButtonPlugin")
    description.set("Adds a header button that marks everything as read")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ReadAllNotificationsButton"

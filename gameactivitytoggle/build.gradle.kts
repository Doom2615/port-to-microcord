plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.gameactivitytoggle")
    entrypoint.set("dev.doom2615.equicord.gameactivitytoggle.GameActivityTogglePlugin")
    description.set("Adds a header button that turns activity sharing on or off")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GameActivityToggle"

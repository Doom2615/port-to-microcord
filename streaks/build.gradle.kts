plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.streaks")
    entrypoint.set("dev.doom2615.equicord.streaks.StreaksPlugin")
    description.set("Counts how many days in a row you and a friend wrote to each other")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Streaks"

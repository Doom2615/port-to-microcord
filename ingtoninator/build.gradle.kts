plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.ingtoninator")
    entrypoint.set("dev.doom2615.equicord.ingtoninator.IngtoninatorPlugin")
    description.set("Adds a button that puts -ington on a random word")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "Ingtoninator"

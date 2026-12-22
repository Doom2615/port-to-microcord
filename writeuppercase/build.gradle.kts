plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.writeuppercase")
    entrypoint.set("dev.doom2615.equicord.writeuppercase.WriteUpperCasePlugin")
    description.set("Capitalizes the first letter of each sentence you send")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "WriteUpperCase"

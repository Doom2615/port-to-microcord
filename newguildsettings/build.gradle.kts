plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.newguildsettings")
    entrypoint.set("dev.doom2615.equicord.newguildsettings.NewGuildSettingsPlugin")
    description.set("Applies your notification settings to servers you join")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NewGuildSettings"

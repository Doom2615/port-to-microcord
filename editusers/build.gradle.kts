plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.editusers")
    entrypoint.set("dev.doom2615.equicord.editusers.EditUsersPlugin")
    description.set("Changes how a person's name and color look, only for you")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "EditUsers"

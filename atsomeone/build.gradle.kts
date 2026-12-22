plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.atsomeone")
    entrypoint.set("dev.doom2615.equicord.atsomeone.AtSomeonePlugin")
    description.set("Replaces @someone with a random member mention")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AtSomeone"

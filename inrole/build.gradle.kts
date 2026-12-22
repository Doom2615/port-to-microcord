plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.inrole")
    entrypoint.set("dev.doom2615.equicord.inrole.InRolePlugin")
    description.set("Adds /inrole to list the loaded members of a role")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "InRole"

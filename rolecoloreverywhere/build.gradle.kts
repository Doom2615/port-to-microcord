plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.rolecoloreverywhere")
    entrypoint.set("dev.doom2615.equicord.rolecoloreverywhere.RoleColorEverywherePlugin")
    description.set("Colors names by role in the voice list, direct mentions and message text")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RoleColorEverywhere"

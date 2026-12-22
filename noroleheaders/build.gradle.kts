plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.noroleheaders")
    entrypoint.set("dev.doom2615.equicord.noroleheaders.NoRoleHeadersPlugin")
    description.set("Removes the role headers from the member list")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "NoRoleHeaders"

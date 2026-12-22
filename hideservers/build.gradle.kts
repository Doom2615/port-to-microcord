plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.hideservers")
    entrypoint.set("dev.doom2615.equicord.hideservers.HideServersPlugin")
    description.set("Hides servers from the server list")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "HideServers"

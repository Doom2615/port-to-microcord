plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.bettermutualservers")
    entrypoint.set("dev.doom2615.equicord.bettermutualservers.BetterMutualServersPlugin")
    description.set("Shows your roles and join dates in mutual servers on a profile")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterMutualServers"

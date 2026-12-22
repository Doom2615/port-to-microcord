plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.serverlistindicators")
    entrypoint.set("dev.doom2615.equicord.serverlistindicators.ServerListIndicatorsPlugin")
    description.set("Shows how many friends are online and how many servers you are in")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ServerListIndicators"

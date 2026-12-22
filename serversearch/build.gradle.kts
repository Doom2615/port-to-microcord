plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.serversearch")
    entrypoint.set("dev.doom2615.equicord.serversearch.ServerSearchPlugin")
    description.set("Finds one of your servers by name")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ServerSearch"

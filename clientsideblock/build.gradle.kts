plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.clientsideblock")
    entrypoint.set("dev.doom2615.equicord.clientsideblock.ClientSideBlockPlugin")
    description.set("Hides everything a person writes, without blocking them on Discord")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ClientSideBlock"

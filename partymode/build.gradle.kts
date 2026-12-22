plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.partymode")
    entrypoint.set("dev.doom2615.equicord.partymode.PartyModePlugin")
    description.set("Cycles the colors of the app through the rainbow")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "PartyMode"

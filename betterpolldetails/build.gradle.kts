plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.betterpolldetails")
    entrypoint.set("dev.doom2615.equicord.betterpolldetails.BetterPollDetailsPlugin")
    description.set("Shows poll votes and percentages before you vote")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterPollDetails"

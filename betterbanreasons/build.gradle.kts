plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.betterbanreasons")
    entrypoint.set("dev.doom2615.equicord.betterbanreasons.BetterBanReasonsPlugin")
    description.set("Bans with one of your saved reasons")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterBanReasons"

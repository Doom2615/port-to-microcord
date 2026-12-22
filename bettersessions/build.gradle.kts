plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.bettersessions")
    entrypoint.set("dev.doom2615.equicord.bettersessions.BetterSessionsPlugin")
    description.set("Shows your logged-in devices with exact times, and your own names for them")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterSessions"

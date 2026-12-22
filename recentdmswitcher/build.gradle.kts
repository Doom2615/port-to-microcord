plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.recentdmswitcher")
    entrypoint.set("dev.doom2615.equicord.recentdmswitcher.RecentDmSwitcherPlugin")
    description.set("Switches between the direct messages you used last")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "RecentDMSwitcher"

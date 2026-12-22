plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.frequentquickswitcher")
    entrypoint.set("dev.doom2615.equicord.frequentquickswitcher.FrequentQuickSwitcherPlugin")
    description.set("Lists the channels you open most")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FrequentQuickSwitcher"

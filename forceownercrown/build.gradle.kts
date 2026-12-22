plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.forceownercrown")
    entrypoint.set("dev.doom2615.equicord.forceownercrown.ForceOwnerCrownPlugin")
    description.set("Shows the owner's crown next to their name in every server")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ForceOwnerCrown"

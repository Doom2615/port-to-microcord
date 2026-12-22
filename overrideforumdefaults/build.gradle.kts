plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.overrideforumdefaults")
    entrypoint.set("dev.doom2615.equicord.overrideforumdefaults.OverrideForumDefaultsPlugin")
    description.set("Sets the layout and order of every forum you did not set yourself")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "OverrideForumDefaults"

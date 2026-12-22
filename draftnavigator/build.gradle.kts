plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.draftnavigator")
    entrypoint.set("dev.doom2615.equicord.draftnavigator.DraftNavigatorPlugin")
    description.set("Lists your unsent drafts and opens their channels")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "DraftNavigator"

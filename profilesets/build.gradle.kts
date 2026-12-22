plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.profilesets")
    entrypoint.set("dev.doom2615.equicord.profilesets.ProfileSetsPlugin")
    description.set("Saves your bio, pronouns and profile color and switches between them")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ProfileSets"

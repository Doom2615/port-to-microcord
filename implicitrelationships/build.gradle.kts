plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.implicitrelationships")
    entrypoint.set("dev.doom2615.equicord.implicitrelationships.ImplicitRelationshipsPlugin")
    description.set("Lists people Discord thinks you know but who are not friends")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ImplicitRelationships"

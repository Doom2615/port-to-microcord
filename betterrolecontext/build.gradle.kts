plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.betterrolecontext")
    entrypoint.set("dev.doom2615.equicord.betterrolecontext.BetterRoleContextPlugin")
    description.set("Shows a role's color, icon, ID and members")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterRoleContext"

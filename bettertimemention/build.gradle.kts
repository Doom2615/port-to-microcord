plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.bettertimemention")
    entrypoint.set("dev.doom2615.equicord.bettertimemention.BetterTimeMentionPlugin")
    description.set("Adds /time for durations and zoned times as Discord timestamps")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BetterTimeMention"

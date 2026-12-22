plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.iconviewer")
    entrypoint.set("dev.doom2615.equicord.iconviewer.IconViewerPlugin")
    description.set("Lists every icon in Microcord and shows it large")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "IconViewer"

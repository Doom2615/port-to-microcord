plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.urlhighlighter")
    entrypoint.set("dev.doom2615.equicord.urlhighlighter.UrlHighlighterPlugin")
    description.set("Highlights links matching your patterns")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "UrlHighlighter"

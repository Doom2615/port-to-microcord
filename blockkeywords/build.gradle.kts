plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.blockkeywords")
    entrypoint.set("dev.doom2615.equicord.blockkeywords.BlockKeywordsPlugin")
    description.set("Hides the text of messages containing blocked words")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "BlockKeywords"

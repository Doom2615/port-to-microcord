plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.reverseimagesearch")
    entrypoint.set("dev.doom2615.equicord.reverseimagesearch.ReverseImageSearchPlugin")
    description.set("Searches the web for an attached image")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "ReverseImageSearch"

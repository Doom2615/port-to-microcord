plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.anonymisefilenames")
    entrypoint.set("dev.doom2615.equicord.anonymisefilenames.AnonymiseFileNamesPlugin")
    description.set("Replaces the names of files you upload")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AnonymiseFileNames"

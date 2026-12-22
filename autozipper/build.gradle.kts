plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.autozipper")
    entrypoint.set("dev.doom2615.equicord.autozipper.AutoZipperPlugin")
    description.set("Zips files of the types you choose before uploading them")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "AutoZipper"

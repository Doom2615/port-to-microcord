plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.duplicatecategory")
    entrypoint.set("dev.doom2615.equicord.duplicatecategory.DuplicateCategoryPlugin")
    description.set("Copies a category with its permissions, and its channels if you want")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "DuplicateCategory"

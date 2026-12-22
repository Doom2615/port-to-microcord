plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.fakeprofilethemes")
    entrypoint.set("dev.doom2615.equicord.fakeprofilethemes.FakeProfileThemesPlugin")
    description.set("Shows profile colors hidden in a bio, and makes that hidden text for your own")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FakeProfileThemes"

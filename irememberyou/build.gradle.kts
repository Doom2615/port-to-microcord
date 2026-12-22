plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.irememberyou")
    entrypoint.set("dev.doom2615.equicord.irememberyou.IRememberYouPlugin")
    description.set("Keeps a list of everyone you talk to and your servers, in case you lose the account")
    manticordVersionMinimum.set(2)
    manticordVersionMaximumExclusive.set(3)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "IRememberYou"

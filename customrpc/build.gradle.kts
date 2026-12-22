plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.customrpc")
    entrypoint.set("dev.doom2615.equicord.customrpc.CustomRpcPlugin")
    description.set("Shows your own custom activity on your profile")
    manticordVersionMinimum.set(3)
    manticordVersionMaximumExclusive.set(4)
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "CustomRpc"

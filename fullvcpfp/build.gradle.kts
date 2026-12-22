plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.fullvcpfp")
    entrypoint.set("dev.doom2615.equicord.fullvcpfp.FullVcpfpPlugin")
    description.set("Lets avatars fill the whole tile in a call")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "FullVCPFP"

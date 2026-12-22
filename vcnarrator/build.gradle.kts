plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.vcnarrator")
    entrypoint.set("dev.doom2615.equicord.vcnarrator.VcNarratorPlugin")
    description.set("Reads out who joins and leaves your voice channel")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "VcNarrator"

androidComponents.onVariants { it.sources.manifests.addStaticManifestFile("src/speech/AndroidManifest.xml") }

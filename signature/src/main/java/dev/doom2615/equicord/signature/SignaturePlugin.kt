package dev.doom2615.equicord.signature

import dev.doom2615.equicord.composerToggle
import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

/** Port of Equicord's Signature. */
private const val NAME = "name"
private const val HEADER = "header"

class SignaturePlugin : ManticordPlugin {
    @Volatile internal var enabled = true

    override val settingsSchema = pluginSettings {
        text(NAME, "Signature", default = "a chronic discord user")
        text(HEADER, "Header", "Put before the signature", ">")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        enabled = true
        scope.composerToggle("✍️", "Signature", { enabled }) { enabled = !enabled }
        scope.interceptContent(SEND) { content ->
            val name = scope.settings.getString(NAME, "a chronic discord user")
            if (!enabled || content.isBlank() || name.isBlank()) content
            else "$content\n${scope.settings.getString(HEADER, ">")} $name"
        }
    }
}

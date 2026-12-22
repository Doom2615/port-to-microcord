package dev.doom2615.equicord.silentmessage

import dev.doom2615.equicord.composerToggle
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginMessageInterceptor
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable

private const val AUTO_DISABLE = "auto_disable"
private const val SUPPRESS_NOTIFICATIONS = 1L shl 12

/** Port of Equicord's SilentMessageToggle (Nuckyz, CatNoir, Z1xus). */
class SilentMessagePlugin : ManticordPlugin {
    @Volatile internal var silent = false

    override val settingsSchema = pluginSettings {
        toggle(AUTO_DISABLE, "Turn off after sending", default = true)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        silent = false
        scope.composerToggle("🔕", "Silent", { silent }) { silent = !silent }
        scope.ui.registerMessageInterceptor(pluginMessageInterceptor("silent", SEND, transform = { message ->
            if (!silent) return@pluginMessageInterceptor message
            if (scope.settings.getBoolean(AUTO_DISABLE, true)) silent = false
            message.copy(flags = (message.flags ?: 0L) or SUPPRESS_NOTIFICATIONS)
        }))
    }
}

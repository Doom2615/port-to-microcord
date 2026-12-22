package dev.doom2615.equicord.customrpc

import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginActivityType
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginActivity
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import rx.Completable
import rx.Subscription

/** Port of Equicord's CustomRPC. */
private const val NAME = "name"

class CustomRpcPlugin : ManticordPlugin {
    private var subscription: Subscription? = null

    override val settingsSchema = pluginSettings {
        text(NAME, "Name", "Nothing is shown while empty")
        choice("type", "Type", default = "PLAYING", options = PluginActivityType.values().map {
            it.name to it.name.lowercase().replaceFirstChar(Char::uppercaseChar)
        })
        text("details", "Details")
        text("state", "State")
        text("button_label", "Button text")
        text("button_url", "Button link", "https:// only")
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        publish(scope)
        subscription = scope.settings.observeChanges().subscribe { publish(scope) }
    }

    override fun stop(): Completable = Completable.fromAction { subscription?.unsubscribe() }

    private fun publish(scope: PluginScope) {
        fun value(key: String) = scope.settings.getString(key).trim()
        val name = value(NAME)
        if (name.isEmpty()) return scope.activities.clearActivity()
        // The host rejects an invalid activity, for example one with an over-long line.
        runCatching {
            scope.activities.setActivity(pluginActivity(name) {
                type = PluginActivityType.values().firstOrNull { it.name == scope.settings.getString("type", "PLAYING") }
                    ?: PluginActivityType.PLAYING
                details = value("details").ifEmpty { null }
                state = value("state").ifEmpty { null }
                val label = value("button_label")
                val url = value("button_url")
                if (label.isNotEmpty() && url.startsWith("https://")) button(label, url)
            })
        }.onFailure { scope.dialogs.alert("Custom RPC", it.message ?: "That activity is not valid.") }
    }
}

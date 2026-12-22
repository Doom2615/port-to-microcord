package dev.doom2615.equicord.googlethat

import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSlashCommand
import java.net.URLEncoder
import rx.Completable

/** Port of Equicord's GoogleThat. */
class GoogleThatPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.ui.registerSlashCommand(pluginSlashCommand("googlethat", "googlethat", "Sends a Google search link", {
            searchLink(it.arguments["query"] as String)
        }) { string("query", "What to search", required = true) })
    }
}

internal fun searchLink(query: String) = "<https://www.google.com/search?q=${URLEncoder.encode(query, "UTF-8")}>"

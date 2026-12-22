package dev.doom2615.equicord.replacegooglesearch

import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.openUrl
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.net.URLEncoder
import rx.Completable

/** Port of Equicord's ReplaceGoogleSearch. */
private const val ENGINE = "engine"
private const val DEFAULT = "https://duckduckgo.com/?q="

class ReplaceGoogleSearchPlugin : ManticordPlugin {
    override val settingsSchema = pluginSettings {
        text(ENGINE, "Search URL", "The query is added at the end", DEFAULT)
    }

    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu("search", "Search Web", PluginContextMenuSurface.MESSAGE) { context ->
            val content = loadedMessage(context.channelId, context.messageId)?.content
            if (content.isNullOrBlank()) {
                scope.dialogs.alert("Search Web", "This message has no text.")
            } else {
                val url = searchUrl(scope.settings.getString(ENGINE, DEFAULT), content)
                if (url == null) scope.dialogs.alert("Search Web", "The search URL must start with https://")
                else scope.runOnMainThread { it.openUrl(url) }
            }
        }
    }
}

internal fun searchUrl(engine: String, query: String) =
    if (!engine.startsWith("https://")) null else engine + URLEncoder.encode(query.take(200), "UTF-8")

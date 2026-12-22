package dev.doom2615.equicord.normalizemessagelinks

import dev.doom2615.equicord.interceptContent
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.EDIT
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.SEND
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's NormalizeMessageLinks. */
class NormalizeMessageLinksPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.interceptContent(SEND, EDIT, RECEIVE, transform = ::normalizeLinks)
    }
}

private val LINK = Regex("https://(?:canary|ptb)\\.(discord(?:app)?\\.com/channels/)")

internal fun normalizeLinks(content: String) = LINK.replace(content, "https://$1")

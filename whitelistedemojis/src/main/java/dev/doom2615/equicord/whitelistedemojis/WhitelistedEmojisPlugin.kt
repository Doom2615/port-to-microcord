package dev.doom2615.equicord.whitelistedemojis

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.interceptContent
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val NAMES = "names"

/** Port of Equicord's WhitelistedEmojis. */
class WhitelistedEmojisPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(NAMES, "Allowed emojis", "Names or IDs, comma separated")
    }

    override fun PluginScope.load() = interceptContent(RECEIVE) { plain(it, parseList(settings.getString(NAMES))) }
}

internal fun plain(text: String, allowed: List<String>) = Regex("<a?:(\\w+):(\\d+)>").replace(text) { match ->
    val (name, id) = match.destructured
    if (name in allowed || id in allowed) match.value else ":$name:"
}

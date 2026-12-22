package dev.doom2615.equicord.hopon

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.openUrl
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val PATTERN = "pattern"
private const val URL_KEY = "url"

/** Port of Equicord's HopOn (ImLvna). */
class HopOnPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(PATTERN, "Pattern (regex)", default = "hop on (\\w+)")
        text(URL_KEY, "Link to open", default = "steam://run/730")
    }

    override fun PluginScope.load() = onNewMessage { message ->
        if (message.channelId == openChannelId && matches(message.content.orEmpty(), settings.getString(PATTERN, "hop on (\\w+)"))) {
            runOnMainThread { it.openUrl(settings.getString(URL_KEY, "steam://run/730")) }
        }
    }
}

internal fun matches(text: String, pattern: String) =
    pattern.isNotEmpty() && runCatching { Regex(pattern, RegexOption.IGNORE_CASE).containsMatchIn(text) }.getOrDefault(false)

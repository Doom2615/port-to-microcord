package dev.doom2615.equicord.autojumptomessage

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.parseList
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings

private const val CHANNELS = "channels"

/** Port of Equicord's AutoJumpToMessage (omaw). */
class AutoJumpToMessagePlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(CHANNELS, "Channel IDs", "Comma separated")
    }

    override fun PluginScope.load() = onNewMessage { message ->
        if (message.channelId.toString() in parseList(settings.getString(CHANNELS)) && message.channelId != openChannelId) {
            open(message.channelId, message.id)
        }
    }
}

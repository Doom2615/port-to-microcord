package dev.doom2615.equicord.ghosted

import com.discord.api.channel.Channel
import com.discord.models.message.Message
import com.discord.stores.StoreChannels
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.onNewMessage
import dev.doom2615.equicord.open
import dev.doom2615.equicord.snowflakeTime
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import dev.mantikafasi.manticord.plugins.api.pluginSettings
import java.util.concurrent.ConcurrentHashMap

private const val HOURS = "hours"

/** Port of Equicord's Ghosted (vei, sadan). */
class GhostedPlugin : Port() {
    override val settingsSchema = pluginSettings {
        text(HOURS, "Hours before a message counts", default = "3")
    }

    override fun PluginScope.load() {
        fun waiting(): List<Channel> {
            val before = System.currentTimeMillis() - (settings.getString(HOURS, "3").toLongOrNull() ?: 3) * 3_600_000
            return StoreStream.getChannels().getChannelsForGuild(StoreChannels.PRIVATE_CHANNELS_ID).values.filter { dm ->
                val last = StoreStream.getMessages().getMessages(dm.id).lastOrNull() ?: previews[dm.id]
                dm.type == Channel.DM && last != null && last.author?.id != myId && last.author?.bot != true && snowflakeTime(last.id) < before
            }
        }
        onNewMessage { if (isDm(it.channelId)) previews[it.channelId] = it }
        headerButton("ghosts", "Unanswered direct messages", { "👻${waiting().size}" }, { waiting().isNotEmpty() }) {
            listPage("Waiting for an answer", "", waiting().map { dm -> Entry(channelName(dm.id)) { it.closePage(); open(dm.id) } })
        }
    }

    private val previews = ConcurrentHashMap<Long, Message>()
}

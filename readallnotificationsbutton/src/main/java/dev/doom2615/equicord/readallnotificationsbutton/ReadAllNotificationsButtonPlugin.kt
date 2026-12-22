package dev.doom2615.equicord.readallnotificationsbutton

import com.discord.stores.StoreChannels
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.headerButton
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's ReadAllNotificationsButton (kemo). */
class ReadAllNotificationsButtonPlugin : Port() {
    override fun PluginScope.load() = headerButton("read", "Read all notifications", { "✅" }) {
        val guilds = StoreStream.getGuilds().getGuilds().keys + StoreChannels.PRIVATE_CHANNELS_ID
        StoreStream.getMessageAck().bulkAck(guilds) { id -> channel(id)?.type in setOf(15, 16) }
        toast("Everything is marked as read")
    }
}

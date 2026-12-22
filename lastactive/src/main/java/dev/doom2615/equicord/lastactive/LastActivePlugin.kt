package dev.doom2615.equicord.lastactive

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.open
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.THREAD
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's LastActive (Crxa). */
class LastActivePlugin : Port() {
    override fun PluginScope.load() {
        fun jump(channelId: Long, userId: Long) {
            StoreStream.getMessages().getMessages(channelId).lastOrNull { it.author?.id == userId }?.let { return open(channelId, it.id) }
            api.getChannelMessages(channelId, null, null, 100).request(this) { messages ->
                val found = messages.filter { it.author?.id == userId }.maxByOrNull { it.id }
                if (found == null) toast("Nothing in the last 100 messages") else open(channelId, found.id)
            }
        }
        menu("mine", "Jump To My Last Message", CHANNEL, THREAD, visible = { it.channelId != null }) { jump(it.channelId!!, myId) }
        menu("theirs", "Jump To Their Last Message", USER, visible = { it.userId != null }) { jump(it.channelId ?: openChannelId, it.userId!!) }
    }
}

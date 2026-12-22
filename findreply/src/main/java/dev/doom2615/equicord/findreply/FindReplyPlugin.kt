package dev.doom2615.equicord.findreply

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.open
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's FindReply (newwares). */
class FindReplyPlugin : Port() {
    override fun PluginScope.load() = menu("find", "Jump To First Reply", MESSAGE) { context ->
        val channelId = context.channelId ?: return@menu
        val messageId = context.messageId ?: return@menu
        val loaded = StoreStream.getMessages().getMessages(channelId).filter { it.messageReference?.messageId == messageId }.minByOrNull { it.id }
        if (loaded != null) open(channelId, loaded.id) else api.getChannelMessages(channelId, null, messageId, 100).request(this) { newer ->
            val reply = newer.filter { it.messageReference?.messageId == messageId }.minByOrNull { it.id }
            if (reply == null) toast("No reply within the next 100 messages") else open(channelId, reply.id)
        }
    }
}

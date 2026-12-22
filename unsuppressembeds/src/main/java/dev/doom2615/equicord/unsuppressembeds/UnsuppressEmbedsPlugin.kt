package dev.doom2615.equicord.unsuppressembeds

import com.discord.api.permission.Permission
import com.discord.restapi.RestAPIParams
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.embeds
import dev.doom2615.equicord.filled
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.myId
import dev.doom2615.equicord.permissions
import dev.doom2615.equicord.request
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

private const val SUPPRESS = 4L

/** Port of Vencord's UnsuppressEmbeds (rad, HypedDomi). */
class UnsuppressEmbedsPlugin : Port() {
    override fun PluginScope.load() = menu("toggle", "Show / Suppress Embeds", MESSAGE, visible = { context ->
        val message = loadedMessage(context.channelId, context.messageId)
        val permissions = StoreStream.getPermissions().getPermissionsByChannel()[context.channelId] ?: 0
        message != null && (message.author?.id == myId || permissions and Permission.MANAGE_MESSAGES != 0L) &&
            (!message.embeds.isNullOrEmpty() || (message.flags ?: 0) and SUPPRESS != 0L)
    }) { context ->
        val message = loadedMessage(context.channelId, context.messageId) ?: return@menu
        val body = RestAPIParams.Message::class.java.filled("flags", (message.flags ?: 0) xor SUPPRESS)
        api.editMessage(message.channelId, message.id, body).request(this)
    }
}

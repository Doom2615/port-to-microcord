package dev.doom2615.equicord.bypasspinprompt

import com.discord.api.permission.Permission
import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.permissions
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's BypassPinPrompt (thororen). */
class BypassPinPromptPlugin : Port() {
    override fun PluginScope.load() = menu("pin", "Pin / Unpin Now", MESSAGE, visible = { context ->
        val permissions = StoreStream.getPermissions().getPermissionsByChannel()[context.channelId] ?: 0
        isDm(context.channelId) || permissions and (Permission.PIN_MESSAGES or Permission.MANAGE_MESSAGES) != 0L
    }) { context ->
        val message = loadedMessage(context.channelId, context.messageId) ?: return@menu
        val change = if (message.pinned == true) api.deleteChannelPin(message.channelId, message.id) else api.addChannelPin(message.channelId, message.id)
        change.request(this) { toast(if (message.pinned == true) "Unpinned" else "Pinned") }
    }
}

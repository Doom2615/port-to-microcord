package dev.doom2615.equicord.fastdeletechannels

import com.discord.api.permission.Permission
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.api
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.isDm
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.permissions
import dev.doom2615.equicord.request
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.CHANNEL
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's FastDeleteChannels (thororen). */
class FastDeleteChannelsPlugin : Port() {
    override fun PluginScope.load() = menu("delete", "Delete Channel Now", CHANNEL, visible = {
        !isDm(it.channelId) && permissions(it.channelId) and Permission.MANAGE_CHANNELS != 0L
    }) { context ->
        val channelId = context.channelId ?: return@menu
        dialogs.confirm("Delete #${channelName(channelId)}?", "Its messages are gone for good.", "Delete") {
            api.deleteChannel(channelId).request(this) { toast("Deleted") }
        }
    }
}

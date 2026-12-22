package dev.doom2615.equicord.voicechatdoubleclick

import com.discord.widgets.channels.list.items.ChannelListItemVoiceChannel
import dev.doom2615.equicord.Port
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's VoiceChatDoubleClick (Ven, D3SOX, AutumnVN). */
class VoiceChatDoubleClickPlugin : Port() {
    override fun PluginScope.load() {
        var last = 0L
        var lastId = 0L
        rows("channels_list", onTap = { _, item ->
            val id = (item as? ChannelListItemVoiceChannel)?.channel?.id ?: return@rows false
            val now = System.currentTimeMillis()
            val second = id == lastId && now - last < 500
            last = now
            lastId = id
            !second
        }) { _, _ -> }
    }
}

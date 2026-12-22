package dev.doom2615.equicord.quickmention

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuContext
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's QuickMention (kemo). */
class QuickMentionPlugin : Port() {
    override fun PluginScope.load() = menu("mention", "Mention", MESSAGE, visible = { it.userId != null || author(it) != null }) { context ->
        StoreStream.getChat().appendMention(user(context.userId) ?: author(context), context.guildId ?: 0)
    }
}

private fun author(context: PluginContextMenuContext) = user(loadedMessage(context.channelId, context.messageId)?.author?.id)

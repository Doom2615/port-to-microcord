package dev.doom2615.equicord.copyemojimarkdown

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Vencord's CopyEmojiMarkdown (HappyEnderman, Vishnya). */
class CopyEmojiMarkdownPlugin : Port() {
    override fun PluginScope.load() = menu("copy", "Copy Emoji Markdown", MESSAGE, visible = {
        emojis(loadedMessage(it.channelId, it.messageId)?.content.orEmpty()).isNotEmpty()
    }) { context ->
        applicationContext.copyToClipboard(emojis(loadedMessage(context.channelId, context.messageId)?.content.orEmpty()).joinToString(" "))
        toast("Copied")
    }
}

internal fun emojis(content: String) = Regex("<a?:\\w+:\\d+>").findAll(content).map { it.value }.distinct().toList()

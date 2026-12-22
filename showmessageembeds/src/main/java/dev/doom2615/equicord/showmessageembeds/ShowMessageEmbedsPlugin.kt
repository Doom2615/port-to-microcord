package dev.doom2615.equicord.showmessageembeds

import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.download
import dev.doom2615.equicord.embeds
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's ShowMessageEmbeds (Suffocate). */
class ShowMessageEmbedsPlugin : Port() {
    override fun PluginScope.load() = menu("show", "Show Link Preview", MESSAGE, visible = { context ->
        loadedMessage(context.channelId, context.messageId)?.let { link(it.content.orEmpty()) != null && it.embeds.isNullOrEmpty() } == true
    }) { context ->
        val link = link(loadedMessage(context.channelId, context.messageId)?.content.orEmpty()) ?: return@menu
        background("Link preview") {
            val page = download(link, 1024 * 1024).decodeToString()
            val text = listOfNotNull(tag(page, "description"), link).joinToString("\n\n")
            showText(tag(page, "title") ?: Regex("<title[^>]*>([^<]+)").find(page)?.groupValues?.get(1)?.trim() ?: "Link", text)
        }
    }
}

private fun link(text: String) = Regex("https://[^\\s<>)]+").find(text)?.value

/** An Open Graph value from a page, whichever way round its attributes are. */
internal fun tag(page: String, name: String): String? = Regex("<meta[^>]+(?:property|name)=[\"']og:$name[\"'][^>]*>", RegexOption.IGNORE_CASE).find(page)
    ?.let { Regex("content=\"([^\"]*)\"|content='([^']*)'").find(it.value) }?.let { it.groupValues[1] + it.groupValues[2] }
    ?.replace("&amp;", "&")?.replace("&quot;", "\"")?.replace("&#39;", "'")?.ifBlank { null }

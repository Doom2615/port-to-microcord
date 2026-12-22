package dev.doom2615.equicord.openinmpv

import android.content.Intent
import android.net.Uri
import com.discord.models.message.Message
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope

/** Port of Equicord's OpenInMpv (Ven). */
class OpenInMpvPlugin : Port() {
    override fun PluginScope.load() = menu("open", "Open In mpv", MESSAGE, visible = { video(loadedMessage(it.channelId, it.messageId)) != null }) { context ->
        val link = video(loadedMessage(context.channelId, context.messageId)) ?: return@menu
        runOnMainThread {
            val intent = Intent(Intent.ACTION_VIEW).setDataAndType(Uri.parse(link), "video/any").setPackage("is.xyz.mpv").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            runCatching { it.startActivity(intent) }.onFailure { toast("Install mpv from F-Droid or Google Play first") }
        }
    }
}

private fun video(message: Message?): String? =
    message?.attachments?.firstOrNull { it.contentType.orEmpty().startsWith("video/") || it.contentType.orEmpty().startsWith("audio/") }?.url
        ?: message?.embeds?.firstOrNull { it.video != null }?.let { it.url ?: it.video?.url }

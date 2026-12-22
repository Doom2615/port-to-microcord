package dev.doom2615.equicord.exportmessages

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.discord.models.message.Message
import dev.doom2615.equicord.background
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.snowflakeTime
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File
import java.util.Date
import rx.Completable

/** Port of the message part of Equicord's ExportMessages (veygax, dat_insanity). */
class ExportMessagesPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        scope.menu("export", "Export Message", PluginContextMenuSurface.MESSAGE) { context ->
            val message = loadedMessage(context.channelId, context.messageId) ?: return@menu
            scope.background("Export Message") {
                val name = "message-${message.id}.txt"
                save(scope.applicationContext, name, format(message))
                scope.toast("Saved $name to Downloads")
            }
        }
    }
}

internal fun format(message: Message): String = buildString {
    append("[${Date(snowflakeTime(message.id))}] ${message.author?.username}: ${message.content.orEmpty()}")
    message.attachments?.takeIf { it.isNotEmpty() }?.let { files ->
        append("\n  Attachments:")
        files.forEach { append("\n    - ${it.filename} (${it.url})") }
    }
    message.embeds?.takeIf { it.isNotEmpty() }?.let { embeds ->
        append("\n  Embeds:")
        embeds.forEach { embed ->
            embed.title?.let { append("\n    Title: $it") }
            embed.description?.let { append("\n    Description: $it") }
            embed.url?.let { append("\n    URL: $it") }
        }
    }
}

private fun save(context: Context, name: String, text: String) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
        val folder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        File(folder, name).writeText(text)
        return
    }
    val values = ContentValues().apply {
        put(MediaStore.MediaColumns.DISPLAY_NAME, name)
        put(MediaStore.MediaColumns.MIME_TYPE, "text/plain")
    }
    val uri = checkNotNull(context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values))
    checkNotNull(context.contentResolver.openOutputStream(uri)).use { it.write(text.toByteArray()) }
}

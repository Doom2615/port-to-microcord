package dev.doom2615.equicord.copyfilecontents

import com.discord.api.message.attachment.MessageAttachment
import dev.doom2615.equicord.background
import dev.doom2615.equicord.copyToClipboard
import dev.doom2615.equicord.download
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's CopyFileContents. */
private const val LIMIT = 1024 * 1024
private val EXTENSIONS = setOf(
    "txt", "log", "md", "json", "xml", "yml", "yaml", "toml", "ini", "cfg", "properties", "csv", "html", "css",
    "js", "ts", "java", "kt", "kts", "py", "rb", "go", "rs", "c", "h", "cpp", "cs", "sh", "bat", "lua", "sql", "diff",
)

class CopyFileContentsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun files(channelId: Long?, messageId: Long?) =
            loadedMessage(channelId, messageId)?.attachments.orEmpty().filter(::isText)
        scope.menu(
            "copy_file", "Copy File Contents", PluginContextMenuSurface.MESSAGE,
            visible = { files(it.channelId, it.messageId).isNotEmpty() },
        ) { context ->
            val files = files(context.channelId, context.messageId)
            scope.background("Copy File Contents") {
                val text = files.joinToString("\n\n") { String(download(it.url, LIMIT), Charsets.UTF_8) }
                scope.runOnMainThread { it.copyToClipboard(text) }
                scope.toast("File contents copied")
            }
        }
    }
}

private fun isText(file: MessageAttachment) =
    file.contentType?.startsWith("text/") == true || isTextName(file.filename)

internal fun isTextName(name: String) = name.substringAfterLast('.', "").lowercase() in EXTENSIONS

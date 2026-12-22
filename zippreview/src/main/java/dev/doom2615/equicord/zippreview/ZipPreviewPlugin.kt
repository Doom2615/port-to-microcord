package dev.doom2615.equicord.zippreview

import dev.doom2615.equicord.background
import dev.doom2615.equicord.download
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.showText
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.ByteArrayInputStream
import java.util.zip.ZipInputStream
import rx.Completable

/** Port of Equicord's ZipPreview. */
private const val LIMIT = 25 * 1024 * 1024
private const val MAX_ENTRIES = 200

class ZipPreviewPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun zip(channelId: Long?, messageId: Long?) = loadedMessage(channelId, messageId)?.attachments.orEmpty()
            .firstOrNull { it.filename.endsWith(".zip", ignoreCase = true) }
        scope.menu(
            "zip", "Preview Zip", PluginContextMenuSurface.MESSAGE,
            visible = { zip(it.channelId, it.messageId) != null },
        ) { context ->
            val file = zip(context.channelId, context.messageId) ?: return@menu
            scope.background("Preview Zip") {
                scope.showText(file.filename, listZip(download(file.url, LIMIT)).joinToString("\n"))
            }
        }
    }
}

/** Entry names only; nothing is extracted to disk. */
internal fun listZip(bytes: ByteArray): List<String> = ZipInputStream(ByteArrayInputStream(bytes)).use { zip ->
    val names = generateSequence { zip.nextEntry }.map { it.name }.take(MAX_ENTRIES + 1).toList()
    if (names.size > MAX_ENTRIES) names.take(MAX_ENTRIES) + "…" else names
}

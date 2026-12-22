package dev.doom2615.equicord.downloadattachments

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.ManticordPlugin
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface
import dev.mantikafasi.manticord.plugins.api.PluginScope
import rx.Completable

/** Port of Equicord's DownloadAllAttachments and VoiceDownload. */
class DownloadAttachmentsPlugin : ManticordPlugin {
    override fun start(scope: PluginScope): Completable = Completable.fromAction {
        fun files(channelId: Long?, messageId: Long?) = loadedMessage(channelId, messageId)?.attachments.orEmpty()
        scope.menu(
            "download", "Download All Attachments", PluginContextMenuSurface.MESSAGE,
            visible = { files(it.channelId, it.messageId).isNotEmpty() },
        ) { context ->
            val manager = scope.applicationContext.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val files = files(context.channelId, context.messageId)
            val started = files.count { file ->
                // Fails on old Android without storage access; counted and reported below.
                runCatching {
                    val name = safeName(file.filename)
                    manager.enqueue(
                        DownloadManager.Request(Uri.parse(file.url))
                            .setTitle(name)
                            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                            .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, name),
                    )
                }.isSuccess
            }
            scope.toast("Downloading $started of ${files.size} files")
        }
    }
}

/** The sender picks the name, so keep it inside the Downloads folder. */
internal fun safeName(name: String) = name.replace(Regex("[/\\\\:]"), "_").trimStart('.').ifBlank { "file" }

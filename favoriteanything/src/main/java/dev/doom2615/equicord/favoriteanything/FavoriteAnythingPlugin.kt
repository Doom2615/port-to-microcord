package dev.doom2615.equicord.favoriteanything

import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.download
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.safeName
import dev.doom2615.equicord.sendFile
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File

private const val LIMIT = 10 * 1024 * 1024

/** Port of Equicord's FavoriteAnything. */
class FavoriteAnythingPlugin : Port() {
    override fun PluginScope.load() {
        val folder = File(storage.filesDir, "favorites").apply { mkdirs() }
        menu("keep", "Favorite Files", MESSAGE, visible = { !loadedMessage(it.channelId, it.messageId)?.attachments.isNullOrEmpty() }) { context ->
            val files = loadedMessage(context.channelId, context.messageId)?.attachments.orEmpty()
            background("Favorite") {
                files.forEach { File(folder, "${it.id}-${safeName(it.filename)}").writeBytes(download(it.url, LIMIT)) }
                toast("Kept ${files.size} files. Send them with /favorites.")
            }
        }
        action("favorites", "Send a file you kept") { context ->
            val channelId = context.channel.channelId
            listPage("Favorite files", "Tap one to send it", folder.listFiles().orEmpty().sortedByDescending { it.lastModified() }.map { file ->
                Entry(file.name.substringAfter('-')) { it.closePage(); sendFile(channelId, file, file.name.substringAfter('-')) }
            })
        }
        action("removefavorite", "Delete a file you kept") {
            listPage("Delete a favorite", "Tap one to delete it", folder.listFiles().orEmpty().map { file ->
                Entry(file.name.substringAfter('-')) { file.delete(); it.closePage() }
            })
        }
    }
}

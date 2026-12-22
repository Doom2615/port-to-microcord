package dev.doom2615.equicord.guildpickerdumper

import com.discord.stores.StoreStream
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.background
import dev.doom2615.equicord.download
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.safeName
import dev.doom2615.equicord.saveFile
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.GUILD
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/** Port of Equicord's GuildPickerDumper (Samwich, Synth, thororen). */
class GuildPickerDumperPlugin : Port() {
    override fun PluginScope.load() = menu("dump", "Download Emojis And Stickers", GUILD, visible = { it.guildId != null }) { context ->
        val guild = StoreStream.getGuilds().getGuild(context.guildId ?: return@menu) ?: return@menu
        background("Download emojis") {
            val emojis = guild.emojis.orEmpty().map {
                val type = if (it.animated == true) "gif" else "png"
                "emojis/${it.name}-${it.id}.$type" to "https://cdn.discordapp.com/emojis/${it.id}.$type?size=128"
            }
            val stickers = guild.stickers.orEmpty().map { "stickers/${safeName(it.name)}-${it.id}.png" to "https://media.discordapp.net/stickers/${it.id}.png" }
            val out = ByteArrayOutputStream()
            var missing = 0
            ZipOutputStream(out).use { zip ->
                (emojis + stickers).forEach { (name, url) ->
                    val bytes = runCatching { download(url, 4 * 1024 * 1024) }.getOrNull()
                    if (bytes == null) missing++ else {
                        zip.putNextEntry(ZipEntry(name))
                        zip.write(bytes)
                    }
                }
            }
            applicationContext.saveFile("${safeName(guild.name)}.zip", "application/zip", out.toByteArray())
            toast("Saved to Downloads" + if (missing > 0) ", $missing could not be loaded" else "")
        }
        toast("Downloading ${guild.emojis.orEmpty().size + guild.stickers.orEmpty().size} files")
    }
}

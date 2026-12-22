package dev.doom2615.equicord.morestickers

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.download
import dev.doom2615.equicord.http
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.loadImage
import dev.doom2615.equicord.px
import dev.doom2615.equicord.saved
import dev.doom2615.equicord.sendFile
import dev.doom2615.equicord.text
import dev.doom2615.equicord.toast
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File

/** Port of Equicord's MoreStickers (Leko, Arjix). */
class MoreStickersPlugin : Port() {
    override fun PluginScope.load() {
        val packs = saved("packs")
        action("addstickers", "Add a LINE sticker pack", { string("link", "Link from store.line.me", required = true) }) { context ->
            val id = Regex("store\\.line\\.me/stickershop/product/(\\d+)").find(context.text("link"))?.groupValues?.get(1)
                ?: return@action dialogs.alert("Stickers", "Use a link like https://store.line.me/stickershop/product/1252985/en")
            background("Stickers") {
                val pack = pack(http("https://store.line.me/stickershop/product/$id/en"))
                check(pack.second.isNotEmpty()) { "LINE does not sell this pack in this country" }
                packs.edit { put(pack.first, pack.second.joinToString(",")) }
                toast("Added ${pack.first}. Send its stickers with /stickers.")
            }
        }
        action("stickers", "Send a sticker from your packs") { context ->
            val channelId = context.channel.channelId
            listPage("Sticker packs", "", packs.keys().map { name ->
                Entry(name) { page ->
                    val ids = packs.text(name).orEmpty().split(",")
                    dialogs.page(name) { view -> grid(view, ids) { id ->
                        view.closePage()
                        page.closePage()
                        background("Stickers") {
                            val file = File(storage.cacheDir, "line-$id.png").apply { writeBytes(download(picture(id), 4 * 1024 * 1024)) }
                            sendFile(channelId, file, "sticker.png")
                        }
                    } }
                }
            })
        }
        action("removestickers", "Remove a sticker pack") {
            listPage("Remove a pack", "Tap one to remove it", packs.keys().map { name -> Entry(name) { packs.edit { remove(name) }; it.closePage() } })
        }
    }
}

private fun picture(id: String) = "https://stickershop.line-scdn.net/stickershop/v1/sticker/$id/android/sticker.png"

private fun grid(context: Context, ids: List<String>, send: (String) -> Unit) = LinearLayout(context).apply {
    orientation = LinearLayout.VERTICAL
    ids.chunked(4).forEach { row ->
        addView(LinearLayout(context).apply {
            row.forEachIndexed { index, id ->
                val image = ImageView(context).apply {
                    contentDescription = "Sticker ${ids.indexOf(id) + 1}"
                    setOnClickListener { send(id) }
                }
                addView(image, LinearLayout.LayoutParams(0, context.px(88), 1f))
                loadImage(picture(id)) { image.setImageBitmap(it) }
                if (index == row.lastIndex) repeat(4 - row.size) { addView(View(context), LinearLayout.LayoutParams(0, 1, 1f)) }
            }
        })
    }
}

/** The name and sticker IDs on a LINE store page. */
internal fun pack(page: String): Pair<String, List<String>> {
    val title = Regex("<title>([^<]+?)(?: – | - |<)").find(page)?.groupValues?.get(1)?.replace("&amp;", "&")?.replace("&#39;", "'")?.trim() ?: "Stickers"
    return title to Regex("/sticker/(\\d+)/").findAll(page).map { it.groupValues[1] }.distinct().toList()
}

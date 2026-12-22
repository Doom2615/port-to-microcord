package dev.doom2615.equicord.petpet

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.avatarUrl
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.decodeImage
import dev.doom2615.equicord.download
import dev.doom2615.equicord.gif
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.openChannelId
import dev.doom2615.equicord.sendFile
import dev.doom2615.equicord.text
import dev.doom2615.equicord.user
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.USER
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File

/** Port of Vencord's PetPet (Ven, u32). */
class PetPetPlugin : Port() {
    override fun PluginScope.load() {
        fun pet(channelId: Long, link: String, delay: Int, size: Int) = background("Petpet") {
            val hands = (0 until 10).map { decodeImage(download("https://raw.githubusercontent.com/VenPlugs/petpet/main/frames/pet$it.gif", 1024 * 1024)) }
            val avatar = decodeImage(download(link, 16 * 1024 * 1024), 256)
            val frames = hands.mapIndexed { index, hand -> frame(avatar, hand, index, size) }
            val file = File(storage.cacheDir, "petpet.gif").apply { writeBytes(gif(frames, delay)) }
            sendFile(channelId, file, "petpet.gif")
        }
        action("petpet", "Pat someone or a picture", {
            string("user", "User ID or mention")
            string("url", "Picture link")
            integer("delay", "Milliseconds per frame, 20 or more")
            integer("resolution", "Size in pixels, up to 256")
        }) { context ->
            val person = user(context.text("user").filter(Char::isDigit).toLongOrNull())
            val link = context.text("url").ifEmpty { person?.let { avatarUrl(it, 256) }.orEmpty() }
            if (!link.startsWith("https://")) dialogs.alert("Petpet", "Choose a user or a picture link.")
            else pet(context.channel.channelId, link, (context.text("delay").toIntOrNull() ?: 20).coerceIn(20, 1000), (context.text("resolution").toIntOrNull() ?: 128).coerceIn(32, 256))
        }
        menu("pet", "Pet", USER, visible = { user(it.userId) != null }) { pet(it.channelId ?: openChannelId, avatarUrl(user(it.userId)!!), 20, 128) }
    }
}

private fun frame(avatar: Bitmap, hand: Bitmap, index: Int, size: Int): Bitmap {
    val step = (if (index < 5) index else 10 - index).toDouble()
    val width = 0.8 + step * 0.02
    val height = 0.8 - step * 0.05
    val left = ((1 - width) * 0.5 + 0.1) * size
    val top = (1 - height - 0.08) * size
    val image = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(image)
    val paint = Paint(Paint.FILTER_BITMAP_FLAG)
    canvas.drawBitmap(avatar, null, RectF(left.toFloat(), top.toFloat(), (left + width * size).toFloat(), (top + height * size).toFloat()), paint)
    canvas.drawBitmap(hand, null, Rect(0, 0, size, size), paint)
    return image
}

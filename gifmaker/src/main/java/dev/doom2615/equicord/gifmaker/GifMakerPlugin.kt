package dev.doom2615.equicord.gifmaker

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.askText
import dev.doom2615.equicord.background
import dev.doom2615.equicord.decodeImage
import dev.doom2615.equicord.download
import dev.doom2615.equicord.gif
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.sendFile
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File

/** Port of Equicord's GifMaker. */
class GifMakerPlugin : Port() {
    override fun PluginScope.load() = menu("caption", "Caption As GIF", MESSAGE, visible = {
        loadedMessage(it.channelId, it.messageId)?.attachments.orEmpty().any { file -> file.width != null }
    }) { context ->
        val file = loadedMessage(context.channelId, context.messageId)?.attachments?.firstOrNull { it.width != null } ?: return@menu
        val channelId = context.channelId ?: return@menu
        askText("Caption", "Text above the picture") { text ->
            background("Caption") {
                val image = captioned(decodeImage(download(file.url, 16 * 1024 * 1024), 480), text)
                val out = File(storage.cacheDir, "caption.gif").apply { writeBytes(gif(listOf(image), 100)) }
                sendFile(channelId, out, "caption.gif")
            }
        }
    }
}

private fun captioned(picture: Bitmap, text: String): Bitmap {
    val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = picture.width / 10f
        typeface = Typeface.DEFAULT_BOLD
        color = Color.BLACK
    }
    @Suppress("DEPRECATION")
    val layout = StaticLayout(text, paint, picture.width, Layout.Alignment.ALIGN_CENTER, 1f, 0f, false)
    val head = layout.height + picture.width / 10
    val image = Bitmap.createBitmap(picture.width, picture.height + head, Bitmap.Config.ARGB_8888)
    Canvas(image).apply {
        drawColor(Color.WHITE)
        save()
        translate(0f, picture.width / 20f)
        layout.draw(this)
        restore()
        drawBitmap(picture, 0f, head.toFloat(), null)
    }
    return image
}

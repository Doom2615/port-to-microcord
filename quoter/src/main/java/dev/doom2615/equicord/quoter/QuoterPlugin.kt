package dev.doom2615.equicord.quoter

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Shader
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.avatarUrl
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channelName
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.decodeImage
import dev.doom2615.equicord.download
import dev.doom2615.equicord.loadedMessage
import dev.doom2615.equicord.menu
import dev.doom2615.equicord.onMain
import dev.doom2615.equicord.sendFile
import dev.doom2615.equicord.text
import dev.doom2615.equicord.user
import dev.doom2615.equicord.userName
import dev.mantikafasi.manticord.plugins.api.PluginContextMenuSurface.MESSAGE
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File

/** Port of Equicord's Quoter (Samwich, thororen). */
class QuoterPlugin : Port() {
    override fun PluginScope.load() = menu("quote", "Quote As Picture", MESSAGE, visible = {
        !loadedMessage(it.channelId, it.messageId)?.content.isNullOrBlank()
    }) { context ->
        val message = loadedMessage(context.channelId, context.messageId) ?: return@menu
        val author = user(message.author?.id) ?: return@menu
        background("Quote") {
            val picture = quote(decodeImage(download(avatarUrl(author, 512), 8 * 1024 * 1024), 512), readable(message.content.orEmpty()), author.globalName ?: author.username, author.username)
            val file = File(storage.cacheDir, "quote.png")
            file.outputStream().use { picture.compress(Bitmap.CompressFormat.PNG, 100, it) }
            onMain {
                dialogs.page("Quote") { view ->
                    LinearLayout(view).apply {
                        orientation = LinearLayout.VERTICAL
                        addView(ImageView(view).apply { adjustViewBounds = true; setImageBitmap(picture) })
                        addView(Button(view).apply {
                            text = "Send"
                            setOnClickListener { sendFile(message.channelId, file, "quote.png"); view.closePage() }
                        })
                    }
                }
            }
        }
    }
}

/** Mentions and custom emojis as the words people see. */
internal fun readable(text: String) = text.replace(Regex("<a?(:\\w+:)\\d+>"), "$1")
    .replace(Regex("<@!?(\\d+)>")) { "@" + userName(it.groupValues[1].toLong()) }
    .replace(Regex("<#(\\d+)>")) { "#" + channelName(it.groupValues[1].toLong()) }.take(600)

private fun quote(avatar: Bitmap, text: String, name: String, username: String): Bitmap {
    val image = Bitmap.createBitmap(1200, 600, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(image)
    canvas.drawColor(Color.BLACK)
    canvas.drawBitmap(avatar, null, Rect(0, 0, 600, 600), Paint(Paint.FILTER_BITMAP_FLAG))
    canvas.drawRect(200f, 0f, 600f, 600f, Paint().apply { shader = LinearGradient(200f, 0f, 600f, 0f, Color.TRANSPARENT, Color.BLACK, Shader.TileMode.CLAMP) })
    val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }
    var layout: StaticLayout
    var size = 60f
    do {
        paint.textSize = size
        @Suppress("DEPRECATION")
        layout = StaticLayout(text, paint, 540, Layout.Alignment.ALIGN_CENTER, 1f, 0f, false)
        size -= 4f
    } while (layout.height > 420 && size > 12f)
    canvas.save()
    canvas.translate(630f, (500 - layout.height) / 2f)
    layout.draw(canvas)
    canvas.restore()
    val small = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.LTGRAY; textSize = 28f; textAlign = Paint.Align.CENTER }
    canvas.drawText("— $name", 900f, 530f, small)
    canvas.drawText("@$username", 900f, 566f, small.apply { alpha = 150; textSize = 22f })
    return image
}

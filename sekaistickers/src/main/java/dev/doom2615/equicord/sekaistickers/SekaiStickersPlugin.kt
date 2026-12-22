package dev.doom2615.equicord.sekaistickers

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import dev.doom2615.equicord.Entry
import dev.doom2615.equicord.Port
import dev.doom2615.equicord.action
import dev.doom2615.equicord.background
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.closePage
import dev.doom2615.equicord.decodeImage
import dev.doom2615.equicord.download
import dev.doom2615.equicord.length
import dev.doom2615.equicord.listPage
import dev.doom2615.equicord.onMain
import dev.doom2615.equicord.sendFile
import dev.doom2615.equicord.text
import dev.mantikafasi.manticord.plugins.api.PluginScope
import java.io.File
import org.json.JSONArray

private const val DATA = "https://raw.githubusercontent.com/TheOriginalAyaka/sekai-stickers/main/src/characters.json"

/** Port of Equicord's SekaiStickers (MaiKokain). */
class SekaiStickersPlugin : Port() {
    override fun PluginScope.load() = action("sekai", "Make a Project Sekai sticker", { string("text", "Text on the sticker", required = true) }) { context ->
        val text = context.text("text")
        val channelId = context.channel.channelId
        background("Sekai stickers") {
            val characters = characters(download(DATA, 1024 * 1024).decodeToString())
            onMain {
                listPage("Characters", "Pick one to send", characters.map { character ->
                    Entry(character.name) {
                        it.closePage()
                        background("Sekai stickers") {
                            val picture = draw(decodeImage(download("https://st.ayaka.one/img/${character.image}", 2 * 1024 * 1024)), character, text)
                            val file = File(storage.cacheDir, "sekai.png")
                            file.outputStream().use { out -> picture.compress(Bitmap.CompressFormat.PNG, 100, out) }
                            sendFile(channelId, file, "sekai.png")
                        }
                    }
                })
            }
        }
    }
}

internal data class Character(val name: String, val image: String, val color: String, val x: Float, val y: Float, val turn: Float, val size: Float)

internal fun characters(json: String): List<Character> {
    val list = JSONArray(json)
    return (0 until list.length()).map(list::getJSONObject).map {
        val text = it.getJSONObject("defaultText")
        fun number(key: String) = text.getDouble(key).toFloat()
        Character(it.getString("name"), it.getString("img"), it.getString("color"), number("x"), number("y"), number("r"), number("s"))
    }
}

/** The original draws on a 296 by 256 canvas with the character in its middle. */
private fun draw(character: Bitmap, info: Character, text: String): Bitmap {
    val image = Bitmap.createBitmap(296, 256, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(image)
    val scale = minOf(296f / character.width, 256f / character.height)
    val left = (296 - character.width * scale) / 2
    val top = (256 - character.height * scale) / 2
    canvas.drawBitmap(character, null, RectF(left, top, 296 - left, 256 - top), Paint(Paint.FILTER_BITMAP_FLAG))
    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = info.size
        typeface = Typeface.DEFAULT_BOLD
        textAlign = Paint.Align.CENTER
        strokeWidth = 9f
        strokeJoin = Paint.Join.ROUND
    }
    val lines = text.split("\\n", "\n")
    // Long text shrinks to stay on the sticker.
    lines.maxOf(paint::measureText).takeIf { it > 280 }?.let { paint.textSize *= 280 / it }
    canvas.translate(info.x, info.y)
    canvas.rotate(Math.toDegrees(info.turn / 10.0).toFloat())
    listOf(Paint.Style.STROKE to Color.WHITE, Paint.Style.FILL to Color.parseColor(info.color)).forEach { (style, color) ->
        paint.style = style
        paint.color = color
        lines.forEachIndexed { index, line -> canvas.drawText(line, 0f, index * paint.textSize, paint) }
    }
    return image
}

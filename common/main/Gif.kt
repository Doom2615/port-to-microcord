package dev.doom2615.equicord

import android.graphics.Bitmap
import java.io.ByteArrayOutputStream

/** A looping GIF of [frames], which must be the same size. */
fun gif(frames: List<Bitmap>, delayMs: Int): ByteArray {
    val width = frames[0].width
    val height = frames[0].height
    return encodeGif(width, height, delayMs, frames.map { frame -> IntArray(width * height).also { frame.getPixels(it, 0, width, 0, 0, width, height) } })
}

private const val CLEAR = 255

/** [frames] hold ARGB pixels. Colors come from a fixed 6x7x6 palette, dithered; 255 is see-through. */
internal fun encodeGif(width: Int, height: Int, delayMs: Int, frames: List<IntArray>): ByteArray {
    val out = ByteArrayOutputStream()
    fun short(value: Int) { out.write(value and 0xFF); out.write(value shr 8 and 0xFF) }
    out.write("GIF89a".toByteArray())
    short(width)
    short(height)
    out.write(0xF7)
    out.write(CLEAR)
    out.write(0)
    for (index in 0 until 256) {
        val used = index.coerceAtMost(251)
        out.write(used / 42 * 255 / 5)
        out.write(used / 6 % 7 * 255 / 6)
        out.write(used % 6 * 255 / 5)
    }
    out.write(byteArrayOf(0x21, 0xFF.toByte(), 11) + "NETSCAPE2.0".toByteArray() + byteArrayOf(3, 1, 0, 0, 0))
    frames.forEach { pixels ->
        out.write(byteArrayOf(0x21, 0xF9.toByte(), 4, 0x09))
        short(delayMs / 10)
        out.write(CLEAR)
        out.write(0)
        out.write(0x2C)
        short(0)
        short(0)
        short(width)
        short(height)
        out.write(0)
        out.write(8)
        val data = compress(IntArray(pixels.size) { color(pixels[it], it % width, it / width) })
        for (start in data.indices step 255) {
            val size = minOf(255, data.size - start)
            out.write(size)
            out.write(data, start, size)
        }
        out.write(0)
    }
    out.write(0x3B)
    return out.toByteArray()
}

private val DITHER = intArrayOf(0, 8, 2, 10, 12, 4, 14, 6, 3, 11, 1, 9, 15, 7, 13, 5)

private fun color(pixel: Int, x: Int, y: Int): Int {
    if (pixel ushr 24 < 128) return CLEAR
    val push = DITHER[y % 4 * 4 + x % 4] * 2 - 15
    fun level(shift: Int, steps: Int) = (((pixel shr shift and 0xFF) + push * 255 / steps / 32).coerceIn(0, 255) * steps + 127) / 255
    return level(16, 5) * 42 + level(8, 6) * 6 + level(0, 5)
}

/** GIF's LZW with 8-bit symbols. */
private fun compress(symbols: IntArray): ByteArray {
    val out = ByteArrayOutputStream()
    var bits = 0
    var count = 0
    fun write(code: Int, size: Int) {
        bits = bits or (code shl count)
        count += size
        while (count >= 8) { out.write(bits and 0xFF); bits = bits ushr 8; count -= 8 }
    }
    val table = HashMap<Int, Int>()
    var next = 258
    var size = 9
    write(256, size)
    var prefix = symbols[0]
    for (index in 1 until symbols.size) {
        val key = prefix shl 8 or symbols[index]
        val known = table[key]
        if (known != null) { prefix = known; continue }
        write(prefix, size)
        if (next < 4096) {
            if (next == 1 shl size) size++
            table[key] = next++
        } else {
            write(256, size)
            table.clear()
            next = 258
            size = 9
        }
        prefix = symbols[index]
    }
    write(prefix, size)
    write(257, size)
    if (count > 0) out.write(bits and 0xFF)
    return out.toByteArray()
}

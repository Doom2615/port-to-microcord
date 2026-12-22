import dev.doom2615.equicord.encodeGif
import org.junit.Assert.assertEquals
import org.junit.Test

class PetPetTest {
    @Test fun `writes a GIF others can read`() {
        // Enough different pixels to fill the code table and start it over.
        val random = java.util.Random(1)
        val colors = intArrayOf(0xFF000000.toInt(), 0xFFFFFFFF.toInt(), 0)
        val pixels = IntArray(200 * 150) { colors[random.nextInt(3)] }
        val bytes = encodeGif(200, 150, 50, listOf(pixels, pixels))
        val image = Class.forName("javax.imageio.ImageIO").getMethod("read", java.io.InputStream::class.java).invoke(null, bytes.inputStream())
        val color = image.javaClass.getMethod("getRGB", Int::class.java, Int::class.java)
        pixels.forEachIndexed { at, pixel ->
            val read = color.invoke(image, at % 200, at / 200) as Int
            if (pixel == 0) assertEquals(0, read ushr 24) else assertEquals(pixel, read)
        }
    }
}

import dev.doom2615.equicord.animalese.letters
import dev.doom2615.equicord.animalese.wav
import org.junit.Assert.assertEquals
import org.junit.Test

class AnimaleseTest {
    @Test fun `maps letters to sounds`() {
        assertEquals(listOf(27, 5), letters("she"))
        assertEquals(listOf(28, 1, 20), letters("thaat"))
        assertEquals(listOf(30), letters("12?"))
    }

    @Test fun `reads samples after other chunks`() {
        val bytes = java.nio.ByteBuffer.allocate(12 + 10 + 12).order(java.nio.ByteOrder.LITTLE_ENDIAN)
        bytes.put("RIFF----WAVE".toByteArray()).put("abcd".toByteArray()).putInt(2).putShort(9)
        bytes.put("data".toByteArray()).putInt(4).putShort(7).putShort(-3)
        assertEquals(listOf<Short>(7, -3), wav(bytes.array()).toList())
    }
}

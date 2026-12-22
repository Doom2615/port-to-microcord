import dev.doom2615.equicord.length
import dev.doom2615.equicord.splitlargemessages.split
import dev.doom2615.equicord.text
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SplitLargeMessagesTest {
    @Test fun `keeps every word within the limit`() {
        val text = (1..900).joinToString(" ") { "word$it" }
        val parts = split(text, 2000)
        assertTrue(parts.all { it.length <= 2000 })
        assertEquals(text, parts.joinToString(" "))
        assertEquals(listOf("aaaaa", "aaaaa", "aa"), split("a".repeat(12), 5))
    }
}

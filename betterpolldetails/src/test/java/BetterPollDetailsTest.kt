import dev.doom2615.equicord.betterpolldetails.result
import org.junit.Assert.assertEquals
import org.junit.Test

class BetterPollDetailsTest {
    @Test fun `counts votes`() {
        assertEquals("a: 1 (33%)\nb: 2 (66%)", result(listOf("a" to 1, "b" to 2)))
        assertEquals("a: 0 (0%)", result(listOf("a" to 0)))
    }
}

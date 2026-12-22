import dev.doom2615.equicord.wigglytext.wiggly
import org.junit.Assert.assertEquals
import org.junit.Test

class WigglyTextTest {
    @Test fun `leaves strikethrough alone`() {
        assertEquals(listOf(3..4), wiggly("a ~hi~ b"))
        assertEquals(emptyList<IntRange>(), wiggly("a ~~hi~~ b"))
    }
}

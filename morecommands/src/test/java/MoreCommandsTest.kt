import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.morecommands.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MoreCommandsTest {
    @Test fun converts() {
        assertEquals("hI tHeRe", mock("HI THERE"))
        assertEquals(".... .. / .-", morse("hi a"))
        assertEquals("hi a", morse(".... .. / .-"))
        assertEquals("a", choose(" a ,"))
        assertEquals(5, FakeScope().start(MoreCommandsPlugin()).commands.size)
    }
}

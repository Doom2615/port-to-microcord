import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.irccolors.*
import org.junit.Assert.assertEquals
import org.junit.Test

class IrcColorsTest {
    @Test fun colors() {
        assertEquals(userColor(1, ""), userColor(1, ""))
        assertEquals(0xFF, userColor(123, "x") ushr 24)
        assertEquals(1, FakeScope().start(IrcColorsPlugin()).decorators.size)
    }
}

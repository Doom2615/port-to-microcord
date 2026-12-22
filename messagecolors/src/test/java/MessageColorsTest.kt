import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.messagecolors.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MessageColorsTest {
    @Test fun finds() {
        assertEquals(listOf(0..6 to 0xFFFF0042.toInt()), findColors("#FF0042 #123 rgb(999,0,0)"))
        assertEquals(0xFF010203.toInt(), findColors("rgb(1, 2, 3)").single().second)
        assertEquals(1, FakeScope().start(MessageColorsPlugin()).decorators.size)
    }
}

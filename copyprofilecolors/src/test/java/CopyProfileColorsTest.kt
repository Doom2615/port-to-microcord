import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.copyprofilecolors.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CopyProfileColorsTest {
    @Test fun formats() {
        assertEquals("#FF0000, #0000FF", hex(listOf(0xFF0000, 0x0000FF)))
        assertEquals(1, FakeScope().start(CopyProfileColorsPlugin()).menuItems.size)
    }
}

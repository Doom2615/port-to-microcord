import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.customusercolors.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CustomUserColorsTest {
    @Test fun parses() {
        assertEquals(mapOf(5L to 0xFFFF0000.toInt()), parseColors("5=#ff0000; bad=#000000; 6=red"))
        assertEquals(1, FakeScope().start(CustomUserColorsPlugin()).decorators.size)
    }
}

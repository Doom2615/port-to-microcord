import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.charactercounter.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CharacterCounterTest {
    @Test fun colors() {
        assertEquals(color(0, 2000), color(999, 2000))
        assertEquals(0xFFF23F43.toInt(), color(1800, 2000))
        assertEquals(1, FakeScope().start(CharacterCounterPlugin()).composers.size)
    }
}

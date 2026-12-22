import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.ingtoninator.*
import org.junit.Assert.assertEquals
import org.junit.Test

class IngtoninatorTest {
    @Test fun suffixes() {
        assertEquals("walkington", ingtoninate("walk") { 0 })
        assertEquals("RUNNINGTON!", ingtoninate("RUNNING!") { 0 })
        assertEquals("a https://x.com", ingtoninate("a https://x.com") { 0 })
        assertEquals(1, FakeScope().start(IngtoninatorPlugin()).composers.size)
    }
}

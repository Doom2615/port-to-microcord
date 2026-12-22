import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.talkinreverse.TalkInReversePlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class TalkInReverseTest {
    private val plugin = TalkInReversePlugin()
    private val host = FakeScope().start(plugin)

    @Test fun reversesOnlyWhenEnabled() {
        assertEquals(1, host.composers.size)
        assertEquals("abc", host.send("abc"))
        plugin.enabled = true
        assertEquals("😀cba", host.send("abc😀"))
    }
}

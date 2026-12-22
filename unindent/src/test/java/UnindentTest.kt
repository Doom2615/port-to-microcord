import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.unindent.UnindentPlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class UnindentTest {
    private val host = FakeScope().start(UnindentPlugin())

    @Test fun unindentsCodeBlocksOnly() {
        assertEquals("  x\n```py\na\n  b\n```", host.send("  x\n```py\n    a\n      b\n```"))
        assertEquals("``` inline ```", host.send("``` inline ```"))
    }
}

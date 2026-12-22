import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.silentmessage.SilentMessagePlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class SilentMessageTest {
    private val plugin = SilentMessagePlugin()
    private val host = FakeScope().start(plugin)

    @Test fun flagsOneMessage() {
        plugin.silent = true
        assertEquals(4096L, host.intercept(FakeScope.message("a")).flags)
        assertEquals(null, host.intercept(FakeScope.message("b")).flags)
    }
}

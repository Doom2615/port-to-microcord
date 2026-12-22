import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.signature.*
import org.junit.Assert.assertEquals
import org.junit.Test

class SignatureTest {
    @Test fun signs() {
        val plugin = SignaturePlugin()
        val host = FakeScope().start(plugin)
        assertEquals("hi\n> a chronic discord user", host.send("hi"))
        assertEquals("", host.send(""))
        plugin.enabled = false
        assertEquals("hi", host.send("hi"))
    }
}

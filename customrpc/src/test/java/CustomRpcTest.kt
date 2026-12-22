import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.customrpc.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CustomRpcTest {
    @Test fun publishesWhenNamed() {
        assertEquals(0, FakeScope().start(CustomRpcPlugin()).activities.size)
        val host = FakeScope().apply { settings["name"] = "Chess" }.start(CustomRpcPlugin())
        assertEquals("Chess", host.activities.single().name)
    }
}

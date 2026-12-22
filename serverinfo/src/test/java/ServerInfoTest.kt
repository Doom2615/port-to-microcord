import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.serverinfo.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ServerInfoTest {
    @Test fun registers() {
        assertEquals(1, FakeScope().start(ServerInfoPlugin()).menuItems.size)
    }
}

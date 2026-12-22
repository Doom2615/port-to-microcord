import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.jumpto.*
import org.junit.Assert.assertEquals
import org.junit.Test

class JumpToTest {
    @Test fun links() {
        assertEquals("https://discord.com/channels/@me/5/5", firstMessageLink(null, 5))
        assertEquals("https://discord.com/channels/1/5/5", firstMessageLink(1, 5))
        assertEquals(1, FakeScope().start(JumpToPlugin()).menuItems.size)
    }
}

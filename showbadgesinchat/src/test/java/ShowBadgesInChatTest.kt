import dev.doom2615.equicord.showbadgesinchat.badges
import dev.doom2615.equicord.user
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ShowBadgesInChatTest {
    @Test fun `reads user flags`() {
        assertEquals("🛠⚡", badges(1 or (1 shl 22)))
        assertNull(badges(0))
    }
}

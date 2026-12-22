import dev.doom2615.equicord.betterinvites.inviteCode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BetterInvitesTest {
    @Test fun `finds the code`() {
        assertEquals("abc-1", inviteCode("join https://discord.gg/abc-1 now"))
        assertEquals("xyz", inviteCode("https://discord.com/invite/xyz"))
        assertNull(inviteCode("https://example.com/xyz"))
    }
}

import dev.doom2615.equicord.channelbadges.badge
import dev.doom2615.equicord.text
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ChannelBadgesTest {
    @Test fun `leaves plain text channels alone`() {
        assertNull(badge(0, false))
        assertEquals("NSFW", badge(0, true))
        assertEquals("Forum", badge(15, false))
    }
}

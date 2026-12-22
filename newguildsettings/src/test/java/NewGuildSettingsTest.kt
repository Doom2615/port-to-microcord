import dev.doom2615.equicord.newguildsettings.joinedNow
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NewGuildSettingsTest {
    @Test fun `ignores servers coming back`() {
        assertTrue(joinedNow(1_000_000, 1_060_000))
        assertFalse(joinedNow(1_000_000, 9_000_000))
        assertFalse(joinedNow(null, 5))
    }
}

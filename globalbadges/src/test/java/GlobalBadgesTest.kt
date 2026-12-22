import dev.doom2615.equicord.globalbadges.names
import org.junit.Assert.assertEquals
import org.junit.Test

class GlobalBadgesTest {
    @Test fun `lists each badge once`() {
        assertEquals("Mod badges\n• A", names("""{"badges":[{"tooltip":"A"},{"tooltip":"A"}]}"""))
        assertEquals("", names("""{"badges":[]}"""))
    }
}

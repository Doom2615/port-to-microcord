import dev.doom2615.equicord.fixfileextensions.better
import org.junit.Assert.assertEquals
import org.junit.Test

class FixFileExtensionsTest {
    @Test fun `only changes known endings`() {
        assertEquals("a.b.jpg", better("a.b.JFIF"))
        assertEquals("a.png", better("a.png"))
        assertEquals("jfif", better("jfif"))
    }
}

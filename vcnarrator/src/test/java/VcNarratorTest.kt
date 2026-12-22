import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.vcnarrator.*
import org.junit.Assert.assertEquals
import org.junit.Test

class VcNarratorTest {
    @Test fun announces() {
        assertEquals(listOf("u3 joined", "u1 left"), announcements(setOf(1, 2), setOf(2, 3)) { "u$it" })
    }
}

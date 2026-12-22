import dev.doom2615.equicord.hopon.matches
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HopOnTest {
    @Test fun `survives a broken pattern`() {
        assertTrue(matches("Hop on cs", "hop on (\\w+)"))
        assertFalse(matches("anything", "("))
        assertFalse(matches("anything", ""))
    }
}

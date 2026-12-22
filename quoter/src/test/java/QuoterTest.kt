import dev.doom2615.equicord.quoter.readable
import org.junit.Assert.assertEquals
import org.junit.Test

class QuoterTest {
    @Test fun `turns emoji codes into names`() = assertEquals("hi :cat: x", readable("hi <a:cat:123> x"))
}

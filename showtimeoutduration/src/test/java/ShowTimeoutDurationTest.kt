import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.showtimeoutduration.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ShowTimeoutDurationTest {
    @Test fun formats() {
        assertEquals("1d 2h", remaining(26 * 3_600_000L + 5000))
        assertEquals("1m 5s", remaining(65_000))
        assertEquals("0s", remaining(500))
        assertEquals(null, remaining(-1))
        assertEquals(1, FakeScope().start(ShowTimeoutDurationPlugin()).messageViews.size)
    }
}

import dev.doom2615.equicord.calltimer.clock
import org.junit.Assert.assertEquals
import org.junit.Test

class CallTimerTest {
    @Test fun `shows hours only when needed`() {
        assertEquals("01:05", clock(65_000))
        assertEquals("2:00:09", clock(7_209_000))
    }
}

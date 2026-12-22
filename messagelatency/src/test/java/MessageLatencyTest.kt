import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.messagelatency.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MessageLatencyTest {
    @Test fun measures() {
        assertEquals("⏱ 5s", latency(5000L shl 22, "1", 2))
        assertEquals(null, latency(1000L shl 22, "1", 2))
        assertEquals(null, latency(5000L shl 22, "abc", 2))
        assertEquals(1, FakeScope().start(MessageLatencyPlugin()).messageViews.size)
    }
}

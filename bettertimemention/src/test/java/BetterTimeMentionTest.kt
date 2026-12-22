import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.bettertimemention.*
import org.junit.Assert.assertEquals
import org.junit.Test

class BetterTimeMentionTest {
    private val noon = 12 * 3_600_000L

    @Test fun parses() {
        assertEquals(noon + 9_000_000, parseTime("2h 30m", noon))
        assertEquals(noon - 86_400_000, parseTime("-1d", noon))
        assertEquals(13 * 3_600_000L, parseTime("UTC+2 15:00", noon))
        assertEquals(15 * 3_600_000L, parseTime("3pm utc", noon))
        assertEquals(32 * 3_600_000L, parseTime("Europe/Berlin 9am", noon))
        assertEquals(null, parseTime("soon", noon))
        assertEquals("time", FakeScope().start(BetterTimeMentionPlugin()).commands.single().name)
    }
}

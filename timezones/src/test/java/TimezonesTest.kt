import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.timezones.*
import org.junit.Assert.assertEquals
import org.junit.Test

class TimezonesTest {
    @Test fun times() {
        assertEquals("01:00", localTime("Europe/Berlin", 0))
        assertEquals(null, localTime("Nope/Where", 0))
        assertEquals(1, FakeScope().start(TimezonesPlugin()).profiles.size)
    }
}

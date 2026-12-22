import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.sendtimestamps.SendTimestampsPlugin
import dev.doom2615.equicord.sendtimestamps.replaceTimes
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SendTimestampsTest {
    private val utc = TimeZone.getTimeZone("UTC")

    @Test fun replacesNextOccurrence() {
        val now = 12 * 3_600_000L // 1970-01-01 12:00 UTC
        assertEquals("<t:46800:t> <t:46800:t>", replaceTimes("`13:00` `1:00 PM`", now, utc))
        assertEquals("<t:126000:t>", replaceTimes("`11:00am`", now, utc))
        assertEquals("<t:86400:t>", replaceTimes("`24:00`", now, utc))
        assertEquals("`99:00` 13:00", replaceTimes("`99:00` 13:00", now, utc))
    }

    @Test fun interceptsSend() {
        assertTrue(FakeScope().start(SendTimestampsPlugin()).send("at `13:00`").startsWith("at <t:"))
    }
}

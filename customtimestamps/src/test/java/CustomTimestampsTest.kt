import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.customtimestamps.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CustomTimestampsTest {
    @Test fun rejectsBadPatterns() {
        assertEquals(null, formatter("bbbb"))
        assertEquals(1, FakeScope().start(CustomTimestampsPlugin()).decorators.size)
    }
}

import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.uservoiceshow.*
import org.junit.Assert.assertEquals
import org.junit.Test

class UserVoiceShowTest {
    @Test fun registers() {
        assertEquals(1, FakeScope().start(UserVoiceShowPlugin()).profiles.size)
    }
}

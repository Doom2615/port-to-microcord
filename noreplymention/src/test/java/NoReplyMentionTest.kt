import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.noreplymention.*
import org.junit.Assert.assertEquals
import org.junit.Test

class NoReplyMentionTest {
    @Test fun leavesOrdinaryMessagesAlone() {
        val message = FakeScope.message("a")
        assertEquals(true, FakeScope().start(NoReplyMentionPlugin()).intercept(message) === message)
    }
}

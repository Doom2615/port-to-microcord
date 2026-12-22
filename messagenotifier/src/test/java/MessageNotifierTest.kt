import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.messagenotifier.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MessageNotifierTest {
    @Test fun onlyNewMessages() {
        assertEquals(true, isNew(0, 1420070400000L))
        assertEquals(false, isNew(0, 1420070500000L))
        FakeScope().start(MessageNotifierPlugin())
    }
}

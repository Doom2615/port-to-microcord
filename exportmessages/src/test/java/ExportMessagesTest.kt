import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.exportmessages.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ExportMessagesTest {
    @Test fun formats() {
        assertEquals(true, format(FakeScope.message("hi\nyou")).endsWith("null: hi\nyou"))
        assertEquals(1, FakeScope().start(ExportMessagesPlugin()).menuItems.size)
    }
}

import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.copyusermention.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CopyUserMentionTest {
    @Test fun registers() {
        assertEquals(1, FakeScope().start(CopyUserMentionPlugin()).menuItems.size)
    }
}

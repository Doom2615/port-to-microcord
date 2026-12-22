import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.copyuserurls.CopyUserUrlsPlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class CopyUserUrlsTest {
    @Test fun registersMenuItem() {
        assertEquals("Copy User URL", FakeScope().start(CopyUserUrlsPlugin()).menuItems.single().title)
    }
}

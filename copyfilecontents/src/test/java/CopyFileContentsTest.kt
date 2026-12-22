import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.copyfilecontents.*
import org.junit.Assert.assertEquals
import org.junit.Test

class CopyFileContentsTest {
    @Test fun recognisesText() {
        assertEquals(true, isTextName("a.LOG"))
        assertEquals(false, isTextName("a.png"))
        assertEquals(1, FakeScope().start(CopyFileContentsPlugin()).menuItems.size)
    }
}

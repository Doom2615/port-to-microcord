import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.viewicons.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ViewIconsTest {
    @Test fun sizes() {
        assertEquals("https://c/a.png?size=4096", fullSize("https://c/a.png?size=80"))
        assertEquals(2, FakeScope().start(ViewIconsPlugin()).menuItems.size)
    }
}

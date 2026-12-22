import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.replacegooglesearch.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ReplaceGoogleSearchTest {
    @Test fun builds() {
        assertEquals("https://s/?q=a+b", searchUrl("https://s/?q=", "a b"))
        assertEquals(null, searchUrl("file:///", "a"))
        assertEquals(1, FakeScope().start(ReplaceGoogleSearchPlugin()).menuItems.size)
    }
}

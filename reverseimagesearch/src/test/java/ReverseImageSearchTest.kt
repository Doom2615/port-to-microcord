import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.reverseimagesearch.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ReverseImageSearchTest {
    @Test fun builds() {
        assertEquals("https://tineye.com/search?url=https%3A%2F%2Fa%2Fb", imageSearchUrl("tineye", "https://a/b"))
        assertEquals(1, FakeScope().start(ReverseImageSearchPlugin()).menuItems.size)
    }
}

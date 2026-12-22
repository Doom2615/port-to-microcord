import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.urlhighlighter.*
import org.junit.Assert.assertEquals
import org.junit.Test

class UrlHighlighterTest {
    @Test fun matches() {
        assertEquals(listOf(2..21), matchingLinks("a https://github.com/x https://b.com", listOf(glob("*github.com*"))))
        assertEquals(1, FakeScope().start(UrlHighlighterPlugin()).decorators.size)
    }
}

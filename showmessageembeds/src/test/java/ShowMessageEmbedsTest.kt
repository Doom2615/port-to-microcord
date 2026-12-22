import dev.doom2615.equicord.showmessageembeds.tag
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ShowMessageEmbedsTest {
    @Test fun `reads page details`() {
        assertEquals("A & B", tag("<meta property=\"og:title\" content=\"A &amp; B\">", "title"))
        assertEquals("x", tag("<meta content='x' property='og:description'/>", "description"))
        assertNull(tag("<html>", "title"))
    }
}

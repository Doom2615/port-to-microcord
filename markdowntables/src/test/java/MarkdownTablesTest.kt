import dev.doom2615.equicord.markdowntables.table
import dev.doom2615.equicord.text
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MarkdownTablesTest {
    @Test fun `lines columns up`() {
        val (text, range) = table("Hi\n| a | bbb |\n|---|---|\n| cc | d |\nbye")!!
        assertEquals("Hi\na  │ bbb\n───┼────\ncc │ d\nbye".lines()[1], text.lines()[1])
        assertEquals("cc │ d", text.lines()[3])
        assertEquals("bye", text.lines()[4])
        assertEquals(text.indexOf("a  │"), range.first)
        assertNull(table("a | b"))
    }
}

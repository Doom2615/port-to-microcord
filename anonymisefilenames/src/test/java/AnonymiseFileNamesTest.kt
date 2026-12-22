import dev.doom2615.equicord.anonymisefilenames.renamed
import org.junit.Assert.assertEquals
import org.junit.Test

class AnonymiseFileNamesTest {
    @Test fun `keeps the ending`() {
        assertEquals("x.png", renamed("my holiday.png", "x"))
        assertEquals("SPOILER_x.tar.gz", renamed("SPOILER_a.b.tar.gz", "x"))
        assertEquals("x", renamed("README", "x"))
    }
}

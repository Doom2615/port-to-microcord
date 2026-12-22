import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.blockkeywords.*
import org.junit.Assert.assertEquals
import org.junit.Test

class BlockKeywordsTest {
    @Test fun matchesWholeWords() {
        val pattern = keywordPattern(listOf("cat", "a.b"))!!
        assertEquals(true, pattern.containsMatchIn("my CAT!"))
        assertEquals(false, pattern.containsMatchIn("concatenate axb"))
        assertEquals(1, FakeScope().start(BlockKeywordsPlugin()).decorators.size)
    }
}

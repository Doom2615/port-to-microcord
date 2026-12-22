import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.moreusertags.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MoreUserTagsTest {
    @Test fun tags() {
        assertEquals("ADMIN", tag(8))
        assertEquals("MOD", tag(2))
        assertEquals(null, tag(1))
        assertEquals(1, FakeScope().start(MoreUserTagsPlugin()).messageViews.size)
    }
}

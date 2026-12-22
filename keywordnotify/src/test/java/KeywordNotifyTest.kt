import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.keywordnotify.*
import org.junit.Assert.assertEquals
import org.junit.Test

class KeywordNotifyTest {
    @Test fun matches() {
        assertEquals("cat", matched("My CAT", listOf("dog", "cat")))
        assertEquals("hi", FakeScope().start(KeywordNotifyPlugin()).intercept(
            FakeScope.message("hi"), dev.mantikafasi.manticord.plugins.api.PluginMessageInterceptionType.RECEIVE,
        ).content)
    }
}

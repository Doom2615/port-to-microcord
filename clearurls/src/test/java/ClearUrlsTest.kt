import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.clearurls.ClearUrlsPlugin
import dev.doom2615.equicord.clearurls.UrlCleaner
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Test

class ClearUrlsTest {
    private val cleaner = UrlCleaner.parse(
        """{"providers":{"global":{"urlPattern":".*","rules":["(?:%3F)?utm_[a-z_]*","ref"],
           "rawRules":["\\/ref=[^\\/?]*"],"exceptions":["keep\\.me"]}}}""",
    )

    @Test fun stripsTrackingOnly() {
        assertEquals(
            "see https://a.com/p?q=a%20b#top.",
            cleaner.clean("see https://a.com/p?utm_source=x&q=a%20b&ref=1#top."),
        )
        assertEquals("<https://a.com/p>", cleaner.clean("<https://a.com/p?utm_id=1>"))
        assertEquals("https://a.com/p?preference=1", cleaner.clean("https://a.com/p?preference=1"))
        assertEquals("https://keep.me/?ref=1", cleaner.clean("https://keep.me/?ref=1"))
    }

    /** Runs against the live rules when CLEARURLS_RULES points at a downloaded copy. */
    @Test fun realRules() {
        val file = System.getenv("CLEARURLS_RULES")?.let(::File) ?: return
        val real = UrlCleaner.parse(file.readText())
        assertEquals("https://example.com/a?id=1", real.clean("https://example.com/a?id=1&utm_source=x&fbclid=y"))
        assertEquals("https://youtu.be/abc?t=5", real.clean("https://youtu.be/abc?si=track&t=5"))
    }

    @Test fun startsAndCleansWhatIsSent() {
        val host = FakeScope()
        val plugin = ClearUrlsPlugin()
        host.start(plugin)
        Thread.sleep(200)
        plugin.cleaner = cleaner
        assertEquals("https://a.com/", host.send("https://a.com/?utm_source=1"))
    }
}

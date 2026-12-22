import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.normalizemessagelinks.*
import org.junit.Assert.assertEquals
import org.junit.Test

class NormalizeMessageLinksTest {
    @Test fun normalizes() {
        val host = FakeScope().start(NormalizeMessageLinksPlugin())
        assertEquals("https://discord.com/channels/1/2", host.send("https://ptb.discord.com/channels/1/2"))
    }
}

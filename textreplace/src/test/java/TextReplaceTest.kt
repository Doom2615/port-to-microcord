import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.textreplace.TextReplacePlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class TextReplaceTest {
    private val host = FakeScope().apply {
        settings["find1"] = " u "
        settings["replace1"] = " you "
        settings["find2"] = "/(\\d+)usd/gi"
        settings["replace2"] = "\$\$\$1"
        settings["find3"] = "/[/"
    }.start(TextReplacePlugin())

    @Test fun appliesPlainAndRegexRules() {
        assertEquals("you owe \$5 and \$6", host.send("u owe 5usd and 6USD"))
        assertEquals("nothing", host.send("nothing"))
    }
}

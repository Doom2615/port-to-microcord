import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.polishwording.PolishWordingPlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class PolishWordingTest {
    private val scope = FakeScope()
    private val host = scope.start(PolishWordingPlugin())

    @Test fun defaultsOnlyFixApostrophes() {
        assertEquals("Don't stop `dont` ok", host.send("Dont stop `dont` ok"))
    }

    @Test fun everything() {
        scope.settings["expand"] = true
        scope.settings["capitalize"] = true
        scope.settings["punctuate"] = true
        assertEquals("Do not. I am here.\nSee https://a.com", host.send("dont. im here\nsee https://a.com"))
    }
}

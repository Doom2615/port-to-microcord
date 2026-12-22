import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.writeuppercase.WriteUpperCasePlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class WriteUpperCaseTest {
    private val host = FakeScope().start(WriteUpperCasePlugin())

    @Test fun capitalizesSentences() {
        assertEquals("Hi there. You? Yes! ok. https://a.b", host.send("hi there. you? yes! ok. https://a.b"))
        assertEquals("A. B. C", host.send("a. b. c"))
    }
}

import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.atsomeone.*
import org.junit.Assert.assertEquals
import org.junit.Test

class AtSomeoneTest {
    @Test fun mentions() {
        assertEquals("hi <@7> @someones", replaceSomeone("hi @someone @someones") { 7 })
        assertEquals("plain", FakeScope().start(AtSomeonePlugin()).send("plain"))
    }
}

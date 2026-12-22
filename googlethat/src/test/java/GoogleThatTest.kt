import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.googlethat.*
import org.junit.Assert.assertEquals
import org.junit.Test

class GoogleThatTest {
    @Test fun encodes() {
        assertEquals("<https://www.google.com/search?q=a+%26+b>", searchLink("a & b"))
        assertEquals(1, FakeScope().start(GoogleThatPlugin()).commands.size)
    }
}

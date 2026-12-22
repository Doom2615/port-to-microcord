import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.pinicon.*
import org.junit.Assert.assertEquals
import org.junit.Test

class PinIconTest {
    @Test fun registers() {
        assertEquals(1, FakeScope().start(PinIconPlugin()).messageViews.size)
    }
}

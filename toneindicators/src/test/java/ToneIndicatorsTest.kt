import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.toneindicators.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ToneIndicatorsTest {
    @Test fun explains() {
        assertEquals("/j = Joking · /srs = Serious", explain("sure /j no /srs", emptyMap()))
        assertEquals(null, explain("see a/j or /nothing", emptyMap()))
        assertEquals(1, FakeScope().start(ToneIndicatorsPlugin()).messageViews.size)
    }
}

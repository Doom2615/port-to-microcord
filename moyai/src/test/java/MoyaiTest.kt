import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.moyai.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MoyaiTest {
    @Test fun counts() {
        assertEquals(2, moyaiCount("🗿 <:moyai:1>"))
        FakeScope().start(MoyaiPlugin())
    }
}

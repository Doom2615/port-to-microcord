import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.showmeyourname.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ShowMeYourNameTest {
    @Test fun formats() {
        assertEquals("Bo (bobby)", formatName("{name} ({username})", "Bo", "bobby", 1))
        assertEquals("bo", formatName("{name} ({username})", "bo", "bo", 1))
        assertEquals(1, FakeScope().start(ShowMeYourNamePlugin()).decorators.size)
    }
}

import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.showrolesinchat.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ShowRolesInChatTest {
    @Test fun registers() {
        assertEquals(1, FakeScope().start(ShowRolesInChatPlugin()).messageViews.size)
    }
}

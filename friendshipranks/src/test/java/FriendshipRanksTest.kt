import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.friendshipranks.*
import org.junit.Assert.assertEquals
import org.junit.Test

class FriendshipRanksTest {
    @Test fun ranks() {
        assertEquals("🌱 Sprout", rank(0))
        assertEquals("⭐ Star", rank(400))
        assertEquals(1, FakeScope().start(FriendshipRanksPlugin()).messageViews.size)
    }
}

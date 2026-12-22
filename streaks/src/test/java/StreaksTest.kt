import dev.doom2615.equicord.streaks.Streak
import org.junit.Assert.assertEquals
import org.junit.Test

class StreaksTest {
    @Test fun `needs both people every day`() {
        var streak = Streak.parse(null).note(10, true)
        assertEquals(0, streak.days(10))
        streak = streak.note(10, false).note(11, false).note(11, true).note(11, true)
        assertEquals(2, streak.days(11))
        assertEquals(2, Streak.parse(streak.toString()).days(12))
        assertEquals(0, streak.days(13))
        assertEquals(1, streak.note(13, true).note(13, false).days(13))
    }
}

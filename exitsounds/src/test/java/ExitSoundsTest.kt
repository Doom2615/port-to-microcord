import dev.doom2615.equicord.exitsounds.soundUrl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ExitSoundsTest {
    @Test fun `takes ids and links`() {
        assertEquals("https://cdn.discordapp.com/soundboard-sounds/12", soundUrl("12"))
        assertEquals("https://a.b/c.mp3", soundUrl("https://a.b/c.mp3"))
        assertNull(soundUrl("boom"))
    }
}

import dev.doom2615.equicord.songlink.songUrl
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SongLinkTest {
    @Test fun `knows music links only`() {
        assertEquals("https://open.spotify.com/track/4cOd", songUrl("listen https://open.spotify.com/track/4cOd?si=1"))
        assertEquals("https://tidal.com/browse/track/12", songUrl("https://tidal.com/browse/track/12"))
        assertNull(songUrl("https://example.com/track/1"))
    }
}

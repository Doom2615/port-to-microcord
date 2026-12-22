import dev.doom2615.equicord.tidalembeds.player
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TidalEmbedsTest {
    @Test fun `builds the player link`() {
        assertEquals("https://embed.tidal.com/albums/5", player("https://tidal.com/album/5"))
        assertNull(player("https://tidal.com/artist/5"))
    }
}

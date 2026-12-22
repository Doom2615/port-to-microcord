import dev.doom2615.equicord.richpresence.Playing
import dev.doom2615.equicord.richpresence.gensokyo
import dev.doom2615.equicord.richpresence.jellyfin
import dev.doom2615.equicord.richpresence.navidrome
import dev.doom2615.equicord.richpresence.osu
import dev.doom2615.equicord.richpresence.statsFm
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RichPresenceTest {
    @Test fun `reads each service`() {
        assertEquals(Playing("Jellyfin", "Song", "Band", "LP"), jellyfin("""[{"UserName":"x"},{"UserName":"Me","NowPlayingItem":{"Name":"Song","AlbumArtist":"Band","Album":"LP"}}]""", "me"))
        assertEquals(Playing("Navidrome", "S", "A", null), navidrome("""{"subsonic-response":{"nowPlaying":{"entry":[{"username":"me","title":"S","artist":"A"}]}}}""", "me"))
        assertNull(navidrome("""{"subsonic-response":{"nowPlaying":{}}}""", "me"))
        assertEquals(Playing("stats.fm", "T", "B", null), statsFm("""{"item":{"track":{"name":"T","artists":[{"name":"B"}]}}}"""))
        assertEquals("T", gensokyo("""{"SONGINFO":{"TITLE":"T","ARTIST":"A","ALBUM":"L"}}""")!!.title)
        assertNull(osu("[]"))
    }
}

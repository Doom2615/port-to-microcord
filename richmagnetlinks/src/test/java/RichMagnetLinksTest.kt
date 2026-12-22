import dev.doom2615.equicord.richmagnetlinks.magnets
import dev.doom2615.equicord.richmagnetlinks.name
import org.junit.Assert.assertEquals
import org.junit.Test

class RichMagnetLinksTest {
    @Test fun `reads the name`() {
        val link = magnets("get magnet:?xt=urn:btih:abc&dn=My+File now").single()
        assertEquals("My File", name(link))
        assertEquals("Torrent", name("magnet:?xt=urn:btih:abc"))
    }
}

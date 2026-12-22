import dev.doom2615.equicord.dearrow.Better
import dev.doom2615.equicord.dearrow.branding
import dev.doom2615.equicord.dearrow.videoId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DearrowTest {
    @Test fun `takes the voted title and picture`() {
        assertEquals("dQw4w9WgXcQ", videoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ&t=1"))
        val found = branding("""{"titles":[{"title":">Better title","votes":2}],"thumbnails":[{"timestamp":1.5,"locked":true,"votes":-1}]}""", "abc")
        assertEquals("Better title", found.title)
        assertTrue(found.thumbnail!!.endsWith("videoID=abc&time=1.5"))
        assertEquals(Better(null, null), branding("""{"titles":[{"title":"x","original":true,"votes":1}]}""", "abc"))
    }
}

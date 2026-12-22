import dev.doom2615.equicord.fileupload.link
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FileUploadTest {
    @Test fun `finds the link in any answer`() {
        assertEquals("https://h/u/a.png", link("""{"files":[{"url":"https:\/\/h\/u\/a.png"}]}"""))
        assertEquals("https://h/a", link("https://h/a\n"))
        assertNull(link("error"))
    }
}

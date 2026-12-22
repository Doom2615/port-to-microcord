import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.downloadattachments.*
import org.junit.Assert.assertEquals
import org.junit.Test

class DownloadAttachmentsTest {
    @Test fun names() {
        assertEquals("_x_y", safeName("../x/y"))
        assertEquals("file", safeName(".."))
        assertEquals(1, FakeScope().start(DownloadAttachmentsPlugin()).menuItems.size)
    }
}

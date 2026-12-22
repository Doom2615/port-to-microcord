import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.zippreview.*
import org.junit.Assert.assertEquals
import org.junit.Test

class ZipPreviewTest {
    @Test fun lists() {
        val bytes = java.io.ByteArrayOutputStream().also { out ->
            java.util.zip.ZipOutputStream(out).use { it.putNextEntry(java.util.zip.ZipEntry("a/b.txt")) }
        }.toByteArray()
        assertEquals(listOf("a/b.txt"), listZip(bytes))
        assertEquals(1, FakeScope().start(ZipPreviewPlugin()).menuItems.size)
    }
}

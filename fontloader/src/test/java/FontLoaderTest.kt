import dev.doom2615.equicord.fontloader.fontFile
import org.junit.Assert.assertEquals
import org.junit.Test

class FontLoaderTest {
    @Test fun `finds the file`() = assertEquals(
        "https://fonts.gstatic.com/s/a.ttf", fontFile("src: url(https://fonts.gstatic.com/s/a.ttf) format('truetype');"),
    )
}

import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.basedecoder.*
import org.junit.Assert.assertEquals
import org.junit.Test

class BaseDecoderTest {
    @Test fun decodes() {
        assertEquals(listOf("hello world"), decodeBase64("see aGVsbG8gd29ybGQ= ok"))
        assertEquals(1, FakeScope().start(BaseDecoderPlugin()).menuItems.size)
    }
}

import dev.doom2615.equicord.fakeprofilethemes.decode
import dev.doom2615.equicord.fakeprofilethemes.encode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class FakeProfileThemesTest {
    @Test fun `colors survive the trip`() {
        assertEquals(listOf(0xff8800, 0x0088ff), decode("my bio" + encode(0xff8800, 0x0088ff)))
        assertNull(decode("my bio"))
    }
}

import dev.doom2615.equicord.cleanchannelname.clean
import org.junit.Assert.assertEquals
import org.junit.Test

class CleanChannelNameTest {
    @Test fun `keeps letters of any language`() {
        assertEquals("general", clean("💬・general"))
        assertEquals("general", clean("『𝐠𝐞𝐧𝐞𝐫𝐚𝐥』"))
        assertEquals("日本語-chat", clean("┃日本語-chat"))
        assertEquals("💬", clean("💬"))
    }
}

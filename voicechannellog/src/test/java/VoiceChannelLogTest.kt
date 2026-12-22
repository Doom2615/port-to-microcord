import com.discord.api.voice.state.VoiceState
import dev.doom2615.equicord.channel
import dev.doom2615.equicord.voicechannellog.change
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VoiceChannelLogTest {
    private fun state(channel: Long?, muted: Boolean = false) =
        VoiceState(1, false, null, muted, false, false, false, false, 5, false, null, null, channel)

    @Test fun `names each change`() {
        assertEquals("joined", change(null, state(1)))
        assertEquals("left", change(state(1), null))
        assertEquals("muted", change(state(1), state(1, muted = true)))
        assertNull(change(state(1), state(1)))
        assertNull(change(null, null))
    }
}

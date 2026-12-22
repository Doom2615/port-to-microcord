import com.discord.api.presence.ClientStatus
import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.platformindicators.*
import org.junit.Assert.assertEquals
import org.junit.Test

class PlatformIndicatorsTest {
    @Test fun icons() {
        assertEquals("📱", platforms(ClientStatus.OFFLINE, ClientStatus.IDLE, ClientStatus.OFFLINE))
        assertEquals(null, platforms(ClientStatus.OFFLINE, ClientStatus.OFFLINE, ClientStatus.OFFLINE))
        assertEquals(1, FakeScope().start(PlatformIndicatorsPlugin()).messageViews.size)
    }
}

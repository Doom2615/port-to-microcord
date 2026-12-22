import dev.doom2615.equicord.messagelinkembeds.links
import org.junit.Assert.assertEquals
import org.junit.Test

class MessageLinkEmbedsTest {
    @Test fun `finds message links`() {
        assertEquals(
            listOf(123456789012345678L to 123456789012345679L),
            links("see https://canary.discord.com/channels/@me/123456789012345678/123456789012345679"),
        )
        assertEquals(emptyList<Pair<Long, Long>>(), links("https://discord.com/channels/@me/123456789012345678"))
    }
}

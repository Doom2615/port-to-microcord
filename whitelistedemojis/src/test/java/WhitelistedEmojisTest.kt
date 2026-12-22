import dev.doom2615.equicord.whitelistedemojis.plain
import org.junit.Assert.assertEquals
import org.junit.Test

class WhitelistedEmojisTest {
    @Test fun `keeps the allowed ones`() =
        assertEquals(":a: <:b:2> <a:c:3>", plain("<:a:1> <:b:2> <a:c:3>", listOf("b", "3")))
}

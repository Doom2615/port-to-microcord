import dev.doom2615.equicord.morestickers.pack
import org.junit.Assert.assertEquals
import org.junit.Test

class MoreStickersTest {
    @Test fun `reads a store page`() = assertEquals(
        "Moon & James" to listOf("12", "13"),
        pack("<title>Moon &amp; James – LINE stickers | LINE STORE</title> x/v1/sticker/12/a.png /sticker/12/b /sticker/13/"),
    )
}

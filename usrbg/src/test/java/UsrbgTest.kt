import dev.doom2615.equicord.usrbg.banners
import org.junit.Assert.assertEquals
import org.junit.Test

class UsrbgTest {
    @Test fun `builds the banner link`() = assertEquals(
        mapOf(7L to "https://x/usrbg/v2/7?ab"),
        banners("""{"endpoint":"https://x","bucket":"usrbg","prefix":"v2/","users":{"7":"ab"}}"""),
    )
}

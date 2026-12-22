import dev.doom2615.equicord.userpfp.avatars
import org.junit.Assert.assertEquals
import org.junit.Test

class UserPfpTest {
    @Test fun `reads the avatar list`() =
        assertEquals(mapOf("1" to "https://a/b.png"), avatars("""{"avatars":{"1":"https://a/b.png","2":"javascript:x"}}"""))
}

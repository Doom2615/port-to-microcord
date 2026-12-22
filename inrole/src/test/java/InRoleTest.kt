import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.inrole.*
import org.junit.Assert.assertEquals
import org.junit.Test

class InRoleTest {
    @Test fun registers() {
        assertEquals("inrole", FakeScope().start(InRolePlugin()).commands.single().name)
    }
}

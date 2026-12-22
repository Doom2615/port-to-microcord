import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.mutualgroupdms.*
import org.junit.Assert.assertEquals
import org.junit.Test

class MutualGroupDmsTest {
    @Test fun registers() {
        assertEquals(1, FakeScope().start(MutualGroupDmsPlugin()).profiles.size)
    }
}

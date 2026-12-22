import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.permissionsviewer.*
import org.junit.Assert.assertEquals
import org.junit.Test

class PermissionsViewerTest {
    @Test fun names() {
        assertEquals("Kick Members, Administrator", permissionNames(0b1010))
        assertEquals("None", permissionNames(0))
        assertEquals(2, FakeScope().start(PermissionsViewerPlugin()).menuItems.size)
    }
}

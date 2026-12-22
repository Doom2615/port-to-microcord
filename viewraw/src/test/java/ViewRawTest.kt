import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.viewraw.ViewRawPlugin
import org.junit.Assert.assertEquals
import org.junit.Test

class ViewRawTest {
    @Test fun registersMenuItem() {
        assertEquals("View Raw", FakeScope().start(ViewRawPlugin()).menuItems.single().title)
    }
}

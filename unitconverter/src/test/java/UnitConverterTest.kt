import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.unitconverter.*
import org.junit.Assert.assertEquals
import org.junit.Test

class UnitConverterTest {
    @Test fun converts() {
        assertEquals(listOf("212F = 100.00 °C", "10 miles = 16.09 km"), convertUnits("212F and 10 miles", true))
        assertEquals(listOf("100 °C = 212.00 °F"), convertUnits("100 °C", false))
        assertEquals(1, FakeScope().start(UnitConverterPlugin()).menuItems.size)
    }
}

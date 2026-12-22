import dev.doom2615.equicord.FakeScope
import dev.doom2615.equicord.relationshipnotifier.*
import org.junit.Assert.assertEquals
import org.junit.Test

class RelationshipNotifierTest {
    @Test fun diffs() {
        assertEquals(setOf(2L), removed(setOf(1, 2), setOf(1, 3)))
        assertEquals(emptySet<Long>(), removed(setOf(1, 2), emptySet()))
    }
}

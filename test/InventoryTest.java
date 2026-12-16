import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for Inventory's secondary methods and common methods.
 */
public class InventoryTest {

    /**
     * Builds an inventory from alternating names and counts.
     *
     * @param args
     *            alternating item names and counts
     * @return the inventory
     */
    private static Inventory inv(String... args) {
        Inventory result = new Inventory1L();
        for (int i = 0; i < args.length; i += 2) {
            result.addItem(args[i], Integer.parseInt(args[i + 1]));
        }
        return result;
    }

    @Test
    public void testContains() {
        Inventory i = inv("apple", "3");
        assertTrue(i.contains("apple"));
        assertFalse(i.contains("bread"));
    }

    @Test
    public void testUseSome() {
        Inventory i = inv("apple", "5");
        i.use("apple", 2);
        assertEquals(inv("apple", "3"), i);
    }

    @Test
    public void testUseAllRemovesItem() {
        Inventory i = inv("apple", "5", "bread", "2");
        i.use("apple", 5);
        assertEquals(inv("bread", "2"), i);
    }

    @Test
    public void testTotalUnits() {
        Inventory i = inv("apple", "3", "bread", "2");
        assertEquals(5, i.totalUnits());
        assertEquals(inv("apple", "3", "bread", "2"), i);
    }

    @Test
    public void testIsEmpty() {
        assertTrue(inv().isEmpty());
        assertFalse(inv("apple", "3").isEmpty());
    }

    @Test
    public void testEquals() {
        assertTrue(inv("apple", "3").equals(inv("apple", "3")));
        assertFalse(inv("apple", "3").equals(inv("apple", "4")));
        assertFalse(inv("apple", "3").equals(null));
    }

    @Test
    public void testHashCode() {
        Inventory a = inv("apple", "3", "bread", "2");
        Inventory b = inv("bread", "2", "apple", "3");
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void testToString() {
        assertEquals("{}", inv().toString());
        assertEquals("{apple=3}", inv("apple", "3").toString());
    }

}

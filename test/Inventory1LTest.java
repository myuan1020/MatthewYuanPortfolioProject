import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for Inventory1L's constructor, Standard methods, and kernel methods.
 */
public class Inventory1LTest {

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
    public void testConstructor() {
        assertEquals(0, new Inventory1L().size());
    }

    @Test
    public void testAddNewItem() {
        Inventory i = inv("apple", "3");
        i.addItem("bread", 2);
        assertEquals(inv("apple", "3", "bread", "2"), i);
    }

    @Test
    public void testAddExistingItem() {
        Inventory i = inv("apple", "3");
        i.addItem("apple", 5);
        assertEquals(inv("apple", "8"), i);
    }

    @Test
    public void testRemoveItem() {
        Inventory i = inv("apple", "3", "bread", "2");
        assertEquals(2, i.removeItem("bread"));
        assertEquals(inv("apple", "3"), i);
    }

    @Test
    public void testCount() {
        Inventory i = inv("apple", "3");
        assertEquals(3, i.count("apple"));
        assertEquals(0, i.count("bread"));
        assertEquals(inv("apple", "3"), i);
    }

    @Test
    public void testAnyItem() {
        Inventory i = inv("apple", "3");
        assertEquals("apple", i.anyItem());
        assertEquals(inv("apple", "3"), i);
    }

    @Test
    public void testSize() {
        assertEquals(2, inv("apple", "3", "bread", "2").size());
    }

    @Test
    public void testClear() {
        Inventory i = inv("apple", "3");
        i.clear();
        assertEquals(inv(), i);
    }

    @Test
    public void testNewInstance() {
        Inventory i = inv("apple", "3");
        assertEquals(inv(), i.newInstance());
    }

    @Test
    public void testTransferFrom() {
        Inventory i = inv("milk", "1");
        Inventory source = inv("apple", "3");
        i.transferFrom(source);
        assertEquals(inv("apple", "3"), i);
        assertEquals(inv(), source);
    }

}
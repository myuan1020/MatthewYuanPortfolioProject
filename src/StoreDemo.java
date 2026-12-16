/**
 * Use case 1: a small store tracking its stock as it sells items.
 */
public final class StoreDemo {

    /**
     * Private constructor so this class cannot be instantiated.
     */
    private StoreDemo() {
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        Inventory store = new Inventory1L();

        store.addItem("apple", 10);
        store.addItem("bread", 4);
        store.addItem("milk", 6);
        System.out.println("Opening stock: " + store);

        store.use("apple", 3);
        store.use("bread", 4);
        System.out.println("After sales: " + store);

        if (!store.contains("bread")) {
            System.out.println("Bread is sold out, restocking.");
            store.addItem("bread", 5);
        }

        System.out.println("Closing stock: " + store);
        System.out.println("Total units on hand: " + store.totalUnits());
    }

}

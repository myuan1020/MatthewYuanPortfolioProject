import components.standard.Standard;

/**
 * Inventory kernel component with primary methods.
 *
 * An Inventory models a collection of distinct item names, each paired with a
 * positive count of how many of that item are in stock.
 */
public interface InventoryKernel extends Standard<Inventory> {

    /**
     * Adds {@code amount} units of {@code item} to this. If {@code item} is not
     * already in this, it is added with a count of {@code amount}.
     *
     * @param item
     *            the name of the item to add
     * @param amount
     *            the number of units to add
     * @updates this
     * @requires amount > 0
     * @ensures the count of item in this = (the count of item in #this) +
     *          amount, and all other items are unchanged
     */
    void addItem(String item, int amount);

    /**
     * Removes {@code item} entirely from this and reports how many units of it
     * there were.
     *
     * @param item
     *            the name of the item to remove
     * @return the count {@code item} had before it was removed
     * @updates this
     * @requires item is in this
     * @ensures item is not in this, all other items are unchanged, and
     *          removeItem = the count of item in #this
     */
    int removeItem(String item);

    /**
     * Reports how many units of {@code item} are in this.
     *
     * @param item
     *            the name of the item to look up
     * @return the count of {@code item}, or 0 if it is not in this
     * @ensures count = the count of item in this if item is in this, and count
     *          = 0 otherwise
     */
    int count(String item);

    /**
     * Reports some item name in this, without removing it.
     *
     * @return the name of an item in this
     * @requires |this| > 0
     * @ensures anyItem is in this
     */
    String anyItem();

    /**
     * Reports the number of distinct items in this.
     *
     * @return the number of distinct items in this
     * @ensures size = |this|
     */
    int size();

}
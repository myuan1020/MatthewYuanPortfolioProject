/**
 * {@code InventoryKernel} enhanced with secondary methods.
 */
public interface Inventory extends InventoryKernel {

    /**
     * Reports whether {@code item} is in this.
     *
     * @param item
     *            the name of the item to look for
     * @return true iff {@code item} is in this
     * @ensures contains = (item is in this)
     */
    boolean contains(String item);

    /**
     * Uses up {@code amount} units of {@code item}. If the count reaches 0, the
     * item is removed from this entirely.
     *
     * @param item
     *            the name of the item to use
     * @param amount
     *            the number of units to use
     * @updates this
     * @requires amount > 0 and the count of item in this >= amount
     * @ensures the count of item in this = (the count of item in #this) -
     *          amount, item is not in this if that count is 0, and all other
     *          items are unchanged
     */
    void use(String item, int amount);

    /**
     * Reports the total number of units across all items in this.
     *
     * @return the sum of the counts of every item in this
     * @ensures totalUnits = the sum of all counts in this
     */
    int totalUnits();

    /**
     * Reports whether this has no items.
     *
     * @return true iff this has no items
     * @ensures isEmpty = (|this| = 0)
     */
    boolean isEmpty();

}
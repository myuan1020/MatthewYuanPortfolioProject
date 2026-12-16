import components.map.Map;
import components.map.Map1L;

/**
 * {@code Inventory} represented as a {@code Map<String, Integer>}, mapping each
 * item name to its count, with implementations of primary methods.
 *
 * @convention every value in $this.items is > 0
 * @correspondence this = $this.items, where each key is an item name and its
 *                 value is how many units of that item are in stock
 */
public class Inventory1L extends InventorySecondary {

    /**
     * Representation of {@code this}.
     */
    private Map<String, Integer> items;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.items = new Map1L<>();
    }

    /**
     * No-argument constructor.
     */
    public Inventory1L() {
        this.createNewRep();
    }

    /*
     * Standard methods
     */

    @Override
    public final Inventory newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(Inventory source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof Inventory1L : "Violation of: source is of dynamic type Inventory1L";

        Inventory1L localSource = (Inventory1L) source;
        this.items = localSource.items;
        localSource.createNewRep();
    }

    /*
     * Kernel methods
     */

    @Override
    public final void addItem(String item, int amount) {
        assert item != null : "Violation of: item is not null";
        assert amount > 0 : "Violation of: amount > 0";

        if (this.items.hasKey(item)) {
            int current = this.items.value(item);
            this.items.replaceValue(item, current + amount);
        } else {
            this.items.add(item, amount);
        }
    }

    @Override
    public final int removeItem(String item) {
        assert item != null : "Violation of: item is not null";
        assert this.items.hasKey(item) : "Violation of: item is in this";

        Map.Pair<String, Integer> removed = this.items.remove(item);
        return removed.value();
    }

    @Override
    public final int count(String item) {
        assert item != null : "Violation of: item is not null";

        int result = 0;
        if (this.items.hasKey(item)) {
            result = this.items.value(item);
        }
        return result;
    }

    @Override
    public final String anyItem() {
        assert this.items.size() > 0 : "Violation of: |this| > 0";

        Map.Pair<String, Integer> pair = this.items.removeAny();
        this.items.add(pair.key(), pair.value());
        return pair.key();
    }

    @Override
    public final int size() {
        return this.items.size();
    }

}
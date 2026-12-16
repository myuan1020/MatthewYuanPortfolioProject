/**
 * Layered implementations of secondary methods for {@code Inventory}, plus the
 * common methods {@code equals}, {@code hashCode}, and {@code toString}.
 *
 * Every method here is written using only kernel and Standard methods.
 */
public abstract class InventorySecondary implements Inventory {

    /*
     * Secondary methods
     */

    @Override
    public final boolean contains(String item) {
        assert item != null : "Violation of: item is not null";

        return this.count(item) > 0;
    }

    @Override
    public final void use(String item, int amount) {
        assert item != null : "Violation of: item is not null";
        assert amount > 0 : "Violation of: amount > 0";
        assert this.count(
                item) >= amount : "Violation of: count of item in this >= amount";

        int current = this.removeItem(item);
        int remaining = current - amount;
        if (remaining > 0) {
            this.addItem(item, remaining);
        }
    }

    @Override
    public final int totalUnits() {
        Inventory temp = this.newInstance();
        int total = 0;

        while (this.size() > 0) {
            String item = this.anyItem();
            int amount = this.removeItem(item);
            total += amount;
            temp.addItem(item, amount);
        }

        this.transferFrom(temp);
        return total;
    }

    @Override
    public final boolean isEmpty() {
        return this.size() == 0;
    }

    /*
     * methods from Object
     */

    @Override
    public final String toString() {
        Inventory temp = this.newInstance();
        StringBuilder result = new StringBuilder("{");
        boolean first = true;

        while (this.size() > 0) {
            String item = this.anyItem();
            int amount = this.removeItem(item);
            if (!first) {
                result.append(", ");
            }
            result.append(item).append("=").append(amount);
            first = false;
            temp.addItem(item, amount);
        }

        this.transferFrom(temp);
        result.append("}");
        return result.toString();
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Inventory)) {
            return false;
        }

        Inventory other = (Inventory) obj;
        if (this.size() != other.size()) {
            return false;
        }

        Inventory temp = this.newInstance();
        boolean same = true;

        while (this.size() > 0) {
            String item = this.anyItem();
            int amount = this.removeItem(item);
            if (other.count(item) != amount) {
                same = false;
            }
            temp.addItem(item, amount);
        }

        this.transferFrom(temp);
        return same;
    }

    @Override
    public final int hashCode() {
        Inventory temp = this.newInstance();
        int hash = 0;

        while (this.size() > 0) {
            String item = this.anyItem();
            int amount = this.removeItem(item);
            hash += item.hashCode() * amount;
            temp.addItem(item, amount);
        }

        this.transferFrom(temp);
        return hash;
    }

}

/**
 * Use case 2: a kitchen pantry that checks whether a recipe can be made, using
 * an Inventory as its representation.
 */
public class Pantry {

    /**
     * Ingredients currently in the pantry.
     */
    private Inventory ingredients;

    /**
     * Creates an empty pantry.
     */
    public Pantry() {
        this.ingredients = new Inventory1L();
    }

    /**
     * Adds groceries to the pantry.
     *
     * @param item
     *            the ingredient
     * @param amount
     *            how many units
     */
    public void stock(String item, int amount) {
        this.ingredients.addItem(item, amount);
    }

    /**
     * Reports whether the pantry has enough of every ingredient in recipe.
     *
     * @param recipe
     *            the ingredients needed
     * @return true iff every ingredient is available in the needed amount
     */
    public boolean canMake(Inventory recipe) {
        Inventory temp = recipe.newInstance();
        boolean enough = true;
        while (recipe.size() > 0) {
            String item = recipe.anyItem();
            int needed = recipe.removeItem(item);
            if (this.ingredients.count(item) < needed) {
                enough = false;
            }
            temp.addItem(item, needed);
        }
        recipe.transferFrom(temp);
        return enough;
    }

    /**
     * Uses up the ingredients for recipe.
     *
     * @param recipe
     *            the ingredients needed
     */
    public void make(Inventory recipe) {
        assert this.canMake(recipe) : "Violation of: pantry has enough";
        Inventory temp = recipe.newInstance();
        while (recipe.size() > 0) {
            String item = recipe.anyItem();
            int needed = recipe.removeItem(item);
            this.ingredients.use(item, needed);
            temp.addItem(item, needed);
        }
        recipe.transferFrom(temp);
    }

    /**
     * Main method demonstrating the pantry.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        Pantry pantry = new Pantry();
        pantry.stock("egg", 6);
        pantry.stock("flour", 3);
        pantry.stock("milk", 2);

        Inventory pancakes = new Inventory1L();
        pancakes.addItem("egg", 2);
        pancakes.addItem("flour", 2);
        pancakes.addItem("milk", 1);

        System.out.println("Can make pancakes? " + pantry.canMake(pancakes));
        pantry.make(pancakes);
        System.out.println("Pantry after cooking: " + pantry.ingredients);
        System.out.println(
                "Can make pancakes again? " + pantry.canMake(pancakes));
    }

}

/**
 * Nine-slot hotbar facade over inventory.
 */
public class Hotbar {
    private final Inventory inventory;
    private int selected;

    /**
     * Creates a hotbar.
     *
     * @param inventory inventory
     */
    public Hotbar(Inventory inventory) {
        this.inventory = inventory;
    }

    /**
     * Selects a slot.
     *
     * @param slot slot
     */
    public void select(int slot) {
        selected = Math.max(0, Math.min(8, slot));
    }

    /**
     * Scrolls selection.
     *
     * @param delta wheel delta
     */
    public void scroll(int delta) {
        selected = (selected + delta + 9) % 9;
    }

    /**
     * Returns selected slot.
     *
     * @return selected slot
     */
    public int selected() {
        return selected;
    }

    /**
     * Returns selected stack.
     *
     * @return stack
     */
    public ItemStack selectedStack() {
        return inventory.get(selected);
    }
}

/**
 * Player inventory with armor, main storage, hotbar, and off hand.
 */
public class Inventory {
    /** Inventory slots. */
    public final ItemStack[] slots = new ItemStack[50];

    /**
     * Creates an inventory.
     */
    public Inventory() {
        for (int i = 0; i < slots.length; i++) {
            slots[i] = new ItemStack();
        }
        slots[0] = new ItemStack(Block.OAK_PLANKS, 32);
        slots[1] = new ItemStack(Block.COBBLESTONE, 32);
        slots[2] = new ItemStack(Block.TORCH, 16);
    }

    /**
     * Adds a stack.
     *
     * @param incoming incoming stack
     * @return true if all items fit
     */
    public boolean add(ItemStack incoming) {
        if (incoming == null || incoming.isEmpty()) {
            return true;
        }
        for (ItemStack slot : slots) {
            if (!slot.isEmpty() && slot.item == incoming.item && slot.block == incoming.block && slot.metadata == incoming.metadata && slot.count < slot.maxStack()) {
                int move = Math.min(incoming.count, slot.maxStack() - slot.count);
                slot.count += move;
                incoming.count -= move;
                if (incoming.count <= 0) {
                    return true;
                }
            }
        }
        for (int i = 0; i < slots.length; i++) {
            if (slots[i].isEmpty()) {
                slots[i] = incoming.copy();
                incoming.count = 0;
                return true;
            }
        }
        return false;
    }

    /**
     * Gets a slot.
     *
     * @param index slot index
     * @return stack
     */
    public ItemStack get(int index) {
        return slots[index];
    }

    /**
     * Sets a slot.
     *
     * @param index index
     * @param stack stack
     */
    public void set(int index, ItemStack stack) {
        slots[index] = stack == null ? new ItemStack() : stack;
    }
}

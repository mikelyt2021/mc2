/**
 * Stack of items or blocks.
 */
public class ItemStack {
    /** Item type. */
    public Item item;
    /** Optional block when item is BLOCK. */
    public Block block;
    /** Quantity. */
    public int count;
    /** Metadata. */
    public int metadata;

    /**
     * Creates an empty stack.
     */
    public ItemStack() {
        this(Item.AIR, null, 0, 0);
    }

    /**
     * Creates an item stack.
     *
     * @param item item
     * @param count count
     */
    public ItemStack(Item item, int count) {
        this(item, null, count, 0);
    }

    /**
     * Creates a block stack.
     *
     * @param block block
     * @param count count
     */
    public ItemStack(Block block, int count) {
        this(Item.BLOCK, block, count, 0);
    }

    /**
     * Creates a stack.
     *
     * @param item item
     * @param block block
     * @param count count
     * @param metadata metadata
     */
    public ItemStack(Item item, Block block, int count, int metadata) {
        this.item = item;
        this.block = block;
        this.count = count;
        this.metadata = metadata;
    }

    /**
     * Checks whether the stack is empty.
     *
     * @return true when empty
     */
    public boolean isEmpty() {
        return item == Item.AIR || count <= 0;
    }

    /**
     * Creates a copy.
     *
     * @return copied stack
     */
    public ItemStack copy() {
        return new ItemStack(item, block, count, metadata);
    }

    /**
     * Gets the display name.
     *
     * @return name
     */
    public String displayName() {
        if (isEmpty()) {
            return "";
        }
        return item == Item.BLOCK && block != null ? block.name : item.name;
    }

    /**
     * Gets maximum stack size.
     *
     * @return maximum stack
     */
    public int maxStack() {
        return item == Item.BLOCK ? 64 : item.maxStack;
    }
}

import java.util.HashMap;
import java.util.Map;

/**
 * Registry for block definitions and drops.
 */
public class BlockRegistry {
    private final Map<Block, ItemStack> drops = new HashMap<>();

    /**
     * Creates a registry with default drops.
     */
    public BlockRegistry() {
        for (Block block : Block.values()) {
            drops.put(block, new ItemStack(block, block == Block.AIR ? 0 : 1));
        }
        drops.put(Block.GRASS, new ItemStack(Block.DIRT, 1));
        drops.put(Block.COAL_ORE, new ItemStack(Item.COAL, 1));
        drops.put(Block.DIAMOND_ORE, new ItemStack(Item.DIAMOND, 1));
        drops.put(Block.REDSTONE_ORE, new ItemStack(Item.REDSTONE, 4));
        drops.put(Block.LAPIS_ORE, new ItemStack(Item.LAPIS, 4));
        drops.put(Block.EMERALD_ORE, new ItemStack(Item.EMERALD, 1));
        drops.put(Block.IRON_ORE, new ItemStack(Item.RAW_IRON, 1));
        drops.put(Block.GOLD_ORE, new ItemStack(Item.RAW_GOLD, 1));
    }

    /**
     * Returns the dropped stack for a block.
     *
     * @param block block
     * @return item stack
     */
    public ItemStack dropFor(Block block) {
        ItemStack stack = drops.get(block);
        return stack == null ? new ItemStack() : stack.copy();
    }
}

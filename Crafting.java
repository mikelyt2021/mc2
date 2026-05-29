import java.util.ArrayList;
import java.util.List;

/**
 * Crafting and furnace recipe database.
 */
public class Crafting {
    /**
     * Recipe record.
     */
    public static class Recipe {
        /** Pattern rows. */
        public final String[] pattern;
        /** Ingredients. */
        public final ItemStack[] ingredients;
        /** Output. */
        public final ItemStack output;

        /**
         * Creates a recipe.
         *
         * @param pattern pattern
         * @param ingredients ingredients
         * @param output output
         */
        public Recipe(String[] pattern, ItemStack[] ingredients, ItemStack output) {
            this.pattern = pattern;
            this.ingredients = ingredients;
            this.output = output;
        }
    }

    private final List<Recipe> recipes = new ArrayList<>();

    /**
     * Creates all recipes.
     */
    public Crafting() {
        recipes.add(new Recipe(new String[]{"L"}, new ItemStack[]{new ItemStack(Block.OAK_LOG, 1)}, new ItemStack(Block.OAK_PLANKS, 4)));
        recipes.add(new Recipe(new String[]{"P", "P"}, new ItemStack[]{new ItemStack(Block.OAK_PLANKS, 2)}, new ItemStack(Item.STICK, 4)));
        recipes.add(new Recipe(new String[]{"PP", "PP"}, new ItemStack[]{new ItemStack(Block.OAK_PLANKS, 4)}, new ItemStack(Block.CRAFTING_TABLE, 1)));
        recipes.add(new Recipe(new String[]{"CCC", "C C", "CCC"}, new ItemStack[]{new ItemStack(Block.COBBLESTONE, 8)}, new ItemStack(Block.FURNACE, 1)));
        recipes.add(new Recipe(new String[]{"PPP", "P P", "PPP"}, new ItemStack[]{new ItemStack(Block.OAK_PLANKS, 8)}, new ItemStack(Block.CHEST, 1)));
        recipes.add(new Recipe(new String[]{"C", "S"}, new ItemStack[]{new ItemStack(Item.COAL, 1), new ItemStack(Item.STICK, 1)}, new ItemStack(Block.TORCH, 4)));
        recipes.add(new Recipe(new String[]{"WWW"}, new ItemStack[]{new ItemStack(Item.WHEAT_ITEM, 3)}, new ItemStack(Item.BREAD, 1)));
        recipes.add(new Recipe(new String[]{"SSS"}, new ItemStack[]{new ItemStack(Block.OAK_PLANKS, 3)}, new ItemStack(Block.SLAB, 6)));
        recipes.add(new Recipe(new String[]{"P  ", "PP ", "PPP"}, new ItemStack[]{new ItemStack(Block.OAK_PLANKS, 6)}, new ItemStack(Block.STAIRS, 4)));
        recipes.add(new Recipe(new String[]{"S S", "SSS", "S S"}, new ItemStack[]{new ItemStack(Item.STICK, 7)}, new ItemStack(Block.LADDER, 3)));
        recipes.add(new Recipe(new String[]{"GSG", "SGS", "GSG"}, new ItemStack[]{new ItemStack(Item.GUNPOWDER, 4), new ItemStack(Block.SAND, 5)}, new ItemStack(Block.TNT, 1)));
    }

    /**
     * Gets recipes.
     *
     * @return recipe list
     */
    public List<Recipe> recipes() {
        return recipes;
    }

    /**
     * Smelts an input stack.
     *
     * @param input input
     * @return output
     */
    public ItemStack smelt(ItemStack input) {
        if (input.item == Item.RAW_IRON) return new ItemStack(Item.IRON_INGOT, 1);
        if (input.item == Item.RAW_GOLD) return new ItemStack(Item.GOLD_INGOT, 1);
        if (input.block == Block.SAND) return new ItemStack(Block.GLASS, 1);
        if (input.block == Block.COBBLESTONE) return new ItemStack(Block.STONE, 1);
        if (input.block == Block.OAK_LOG) return new ItemStack(Item.CHARCOAL, 1);
        if (input.item == Item.RAW_BEEF) return new ItemStack(Item.COOKED_BEEF, 1);
        if (input.item == Item.RAW_PORK) return new ItemStack(Item.COOKED_PORK, 1);
        if (input.item == Item.RAW_CHICKEN) return new ItemStack(Item.COOKED_CHICKEN, 1);
        return new ItemStack();
    }
}

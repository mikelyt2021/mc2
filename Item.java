/**
 * Item type used by stacks and recipes.
 */
public enum Item {
    AIR("Air", 64),
    BLOCK("Block", 64),
    STICK("Stick", 64),
    COAL("Coal", 64),
    CHARCOAL("Charcoal", 64),
    RAW_IRON("Raw Iron", 64),
    IRON_INGOT("Iron Ingot", 64),
    RAW_GOLD("Raw Gold", 64),
    GOLD_INGOT("Gold Ingot", 64),
    DIAMOND("Diamond", 64),
    REDSTONE("Redstone", 64),
    LAPIS("Lapis", 64),
    EMERALD("Emerald", 64),
    COPPER_INGOT("Copper Ingot", 64),
    LEATHER("Leather", 64),
    WOOL("Wool", 64),
    RAW_BEEF("Raw Beef", 64),
    COOKED_BEEF("Cooked Beef", 64),
    RAW_PORK("Raw Pork", 64),
    COOKED_PORK("Cooked Pork", 64),
    RAW_CHICKEN("Raw Chicken", 64),
    COOKED_CHICKEN("Cooked Chicken", 64),
    FEATHER("Feather", 64),
    EGG("Egg", 16),
    WHEAT_ITEM("Wheat", 64),
    BREAD("Bread", 64),
    GUNPOWDER("Gunpowder", 64),
    BOOK("Book", 64),
    WOODEN_PICKAXE("Wooden Pickaxe", 1),
    STONE_PICKAXE("Stone Pickaxe", 1),
    IRON_PICKAXE("Iron Pickaxe", 1),
    GOLD_PICKAXE("Gold Pickaxe", 1),
    DIAMOND_PICKAXE("Diamond Pickaxe", 1),
    WOODEN_AXE("Wooden Axe", 1),
    STONE_AXE("Stone Axe", 1),
    IRON_AXE("Iron Axe", 1),
    GOLD_AXE("Gold Axe", 1),
    DIAMOND_AXE("Diamond Axe", 1),
    WOODEN_SHOVEL("Wooden Shovel", 1),
    STONE_SHOVEL("Stone Shovel", 1),
    IRON_SHOVEL("Iron Shovel", 1),
    GOLD_SHOVEL("Gold Shovel", 1),
    DIAMOND_SHOVEL("Diamond Shovel", 1),
    WOODEN_SWORD("Wooden Sword", 1),
    STONE_SWORD("Stone Sword", 1),
    IRON_SWORD("Iron Sword", 1),
    DIAMOND_SWORD("Diamond Sword", 1),
    WOODEN_HOE("Wooden Hoe", 1),
    STONE_HOE("Stone Hoe", 1),
    IRON_HOE("Iron Hoe", 1),
    GOLD_HOE("Gold Hoe", 1),
    DIAMOND_HOE("Diamond Hoe", 1),
    HELMET("Helmet", 1),
    CHESTPLATE("Chestplate", 1),
    LEGGINGS("Leggings", 1),
    BOOTS("Boots", 1),
    ARROW("Arrow", 64),
    SLIMEBALL("Slimeball", 64);

    /** Display name. */
    public final String name;
    /** Maximum stack size. */
    public final int maxStack;

    Item(String name, int maxStack) {
        this.name = name;
        this.maxStack = maxStack;
    }
}

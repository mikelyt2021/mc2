import java.awt.Color;

/**
 * Block type with gameplay and rendering properties.
 */
public enum Block {
    AIR(0, "Air", 0, "none", false, false, 0, 0, Color.BLACK),
    GRASS(1, "Grass", 0.6, "shovel", true, true, 0, 15, new Color(80, 170, 70)),
    DIRT(2, "Dirt", 0.5, "shovel", true, true, 0, 15, new Color(119, 79, 45)),
    STONE(3, "Stone", 1.5, "pickaxe", true, true, 0, 15, new Color(115, 115, 115)),
    COBBLESTONE(4, "Cobblestone", 2, "pickaxe", true, true, 0, 15, new Color(95, 95, 95)),
    SAND(5, "Sand", 0.5, "shovel", true, true, 0, 15, new Color(218, 203, 135)),
    GRAVEL(6, "Gravel", 0.6, "shovel", true, true, 0, 15, new Color(125, 120, 118)),
    BEDROCK(7, "Bedrock", -1, "none", true, true, 0, 15, new Color(45, 45, 45)),
    SANDSTONE(8, "Sandstone", 0.8, "pickaxe", true, true, 0, 15, new Color(209, 190, 125)),
    SNOW_LAYER(9, "Snow Layer", 0.1, "shovel", false, false, 0, 1, Color.WHITE),
    SNOW_BLOCK(10, "Snow Block", 0.2, "shovel", true, true, 0, 15, Color.WHITE),
    ICE(11, "Ice", 0.5, "pickaxe", false, true, 0, 3, new Color(150, 210, 255, 170)),
    CLAY(12, "Clay", 0.6, "shovel", true, true, 0, 15, new Color(150, 160, 170)),
    MYCELIUM(13, "Mycelium", 0.6, "shovel", true, true, 0, 15, new Color(115, 92, 125)),
    PODZOL(14, "Podzol", 0.6, "shovel", true, true, 0, 15, new Color(100, 75, 45)),
    GRANITE(15, "Granite", 1.5, "pickaxe", true, true, 0, 15, new Color(150, 100, 82)),
    DIORITE(16, "Diorite", 1.5, "pickaxe", true, true, 0, 15, new Color(185, 185, 185)),
    ANDESITE(17, "Andesite", 1.5, "pickaxe", true, true, 0, 15, new Color(125, 130, 125)),
    DEEPSLATE(18, "Deepslate", 3, "pickaxe", true, true, 0, 15, new Color(55, 58, 65)),
    TUFF(19, "Tuff", 1.5, "pickaxe", true, true, 0, 15, new Color(90, 98, 90)),
    CALCITE(20, "Calcite", 0.75, "pickaxe", true, true, 0, 15, new Color(220, 218, 205)),
    OAK_LOG(21, "Oak Log", 2, "axe", true, true, 0, 15, new Color(120, 82, 45)),
    SPRUCE_LOG(22, "Spruce Log", 2, "axe", true, true, 0, 15, new Color(82, 55, 32)),
    BIRCH_LOG(23, "Birch Log", 2, "axe", true, true, 0, 15, new Color(205, 195, 150)),
    JUNGLE_LOG(24, "Jungle Log", 2, "axe", true, true, 0, 15, new Color(135, 82, 55)),
    OAK_PLANKS(25, "Oak Planks", 2, "axe", true, true, 0, 15, new Color(168, 130, 72)),
    SPRUCE_PLANKS(26, "Spruce Planks", 2, "axe", true, true, 0, 15, new Color(112, 77, 45)),
    BIRCH_PLANKS(27, "Birch Planks", 2, "axe", true, true, 0, 15, new Color(206, 180, 105)),
    JUNGLE_PLANKS(28, "Jungle Planks", 2, "axe", true, true, 0, 15, new Color(160, 100, 72)),
    OAK_LEAVES(29, "Oak Leaves", 0.2, "shears", false, true, 0, 2, new Color(55, 145, 60, 150)),
    SPRUCE_LEAVES(30, "Spruce Leaves", 0.2, "shears", false, true, 0, 2, new Color(40, 105, 65, 150)),
    BIRCH_LEAVES(31, "Birch Leaves", 0.2, "shears", false, true, 0, 2, new Color(95, 160, 65, 150)),
    JUNGLE_LEAVES(32, "Jungle Leaves", 0.2, "shears", false, true, 0, 2, new Color(35, 130, 45, 150)),
    COAL_ORE(33, "Coal Ore", 3, "pickaxe", true, true, 0, 15, new Color(70, 70, 70)),
    IRON_ORE(34, "Iron Ore", 3, "pickaxe", true, true, 0, 15, new Color(170, 130, 105)),
    GOLD_ORE(35, "Gold Ore", 3, "pickaxe", true, true, 0, 15, new Color(225, 185, 55)),
    DIAMOND_ORE(36, "Diamond Ore", 3, "pickaxe", true, true, 0, 15, new Color(75, 215, 225)),
    REDSTONE_ORE(37, "Redstone Ore", 3, "pickaxe", true, true, 6, 15, new Color(180, 35, 35)),
    LAPIS_ORE(38, "Lapis Ore", 3, "pickaxe", true, true, 0, 15, new Color(45, 75, 180)),
    EMERALD_ORE(39, "Emerald Ore", 3, "pickaxe", true, true, 0, 15, new Color(45, 205, 95)),
    COPPER_ORE(40, "Copper Ore", 3, "pickaxe", true, true, 0, 15, new Color(195, 110, 70)),
    IRON_BLOCK(41, "Iron Block", 5, "pickaxe", true, true, 0, 15, new Color(210, 210, 205)),
    GOLD_BLOCK(42, "Gold Block", 3, "pickaxe", true, true, 0, 15, new Color(245, 210, 60)),
    DIAMOND_BLOCK(43, "Diamond Block", 5, "pickaxe", true, true, 0, 15, new Color(80, 235, 235)),
    COAL_BLOCK(44, "Coal Block", 5, "pickaxe", true, true, 0, 15, new Color(35, 35, 35)),
    COPPER_BLOCK(45, "Copper Block", 3, "pickaxe", true, true, 0, 15, new Color(190, 105, 65)),
    BRICKS(46, "Bricks", 2, "pickaxe", true, true, 0, 15, new Color(150, 72, 55)),
    STONE_BRICKS(47, "Stone Bricks", 1.5, "pickaxe", true, true, 0, 15, new Color(105, 105, 105)),
    MOSSY_STONE_BRICKS(48, "Mossy Stone Bricks", 1.5, "pickaxe", true, true, 0, 15, new Color(80, 110, 80)),
    CRACKED_STONE_BRICKS(49, "Cracked Stone Bricks", 1.5, "pickaxe", true, true, 0, 15, new Color(80, 80, 80)),
    OBSIDIAN(50, "Obsidian", 50, "pickaxe", true, true, 0, 15, new Color(35, 22, 55)),
    NETHERRACK(51, "Netherrack", 0.4, "pickaxe", true, true, 0, 15, new Color(120, 42, 42)),
    SOUL_SAND(52, "Soul Sand", 0.5, "shovel", true, true, 0, 15, new Color(85, 65, 50)),
    GLOWSTONE(53, "Glowstone", 0.3, "pickaxe", true, true, 15, 15, new Color(240, 220, 120)),
    GLASS(54, "Glass", 0.3, "pickaxe", false, true, 0, 1, new Color(185, 230, 240, 90)),
    BOOKSHELF(55, "Bookshelf", 1.5, "axe", true, true, 0, 15, new Color(145, 105, 55)),
    CRAFTING_TABLE(56, "Crafting Table", 2.5, "axe", true, true, 0, 15, new Color(140, 90, 45)),
    FURNACE(57, "Furnace", 3.5, "pickaxe", true, true, 0, 15, new Color(95, 95, 90)),
    WATER(58, "Water", 100, "bucket", false, false, 0, 1, new Color(55, 100, 230, 135)),
    LAVA(59, "Lava", 100, "bucket", false, false, 15, 1, new Color(245, 95, 25, 190)),
    TALL_GRASS(60, "Tall Grass", 0, "shears", false, false, 0, 0, new Color(80, 170, 60)),
    FERN(61, "Fern", 0, "shears", false, false, 0, 0, new Color(55, 135, 70)),
    DEAD_BUSH(62, "Dead Bush", 0, "shears", false, false, 0, 0, new Color(130, 95, 55)),
    DANDELION(63, "Dandelion", 0, "none", false, false, 0, 0, Color.YELLOW),
    POPPY(64, "Poppy", 0, "none", false, false, 0, 0, Color.RED),
    BLUE_ORCHID(65, "Blue Orchid", 0, "none", false, false, 0, 0, Color.CYAN),
    ALLIUM(66, "Allium", 0, "none", false, false, 0, 0, new Color(180, 95, 210)),
    CACTUS(67, "Cactus", 0.4, "axe", true, true, 0, 15, new Color(45, 145, 65)),
    SUGAR_CANE(68, "Sugar Cane", 0, "none", false, false, 0, 0, new Color(100, 190, 75)),
    WHEAT(69, "Wheat", 0, "none", false, false, 0, 0, new Color(210, 175, 55)),
    TORCH(70, "Torch", 0, "none", false, false, 14, 0, new Color(240, 170, 60)),
    CHEST(71, "Chest", 2.5, "axe", true, true, 0, 15, new Color(150, 95, 35)),
    TNT(72, "TNT", 0, "none", true, true, 0, 15, new Color(200, 45, 40)),
    LADDER(73, "Ladder", 0.4, "axe", false, false, 0, 0, new Color(150, 105, 55)),
    TRAPDOOR(74, "Trapdoor", 3, "axe", false, true, 0, 15, new Color(120, 80, 40)),
    DOOR(75, "Door", 3, "axe", false, true, 0, 15, new Color(145, 95, 45)),
    SLAB(76, "Slab", 2, "pickaxe", true, true, 0, 15, new Color(130, 130, 130)),
    STAIRS(77, "Stairs", 2, "pickaxe", true, true, 0, 15, new Color(130, 130, 130)),
    FENCE(78, "Fence", 2, "axe", false, true, 0, 15, new Color(150, 95, 50)),
    FENCE_GATE(79, "Fence Gate", 2, "axe", false, true, 0, 15, new Color(150, 95, 50)),
    PRESSURE_PLATE(80, "Pressure Plate", 0.5, "axe", false, false, 0, 0, new Color(145, 105, 60)),
    LEVER(81, "Lever", 0.5, "pickaxe", false, false, 0, 0, new Color(120, 110, 90)),
    BUTTON(82, "Button", 0.5, "pickaxe", false, false, 0, 0, new Color(130, 130, 130)),
    REDSTONE_WIRE(83, "Redstone Wire", 0, "none", false, false, 7, 0, new Color(180, 25, 25)),
    SIGN(84, "Sign", 1, "axe", false, false, 0, 0, new Color(165, 115, 55)),
    BED(85, "Bed", 0.2, "axe", false, true, 0, 0, new Color(180, 40, 40)),
    SPAWNER(86, "Spawner", 5, "pickaxe", false, true, 3, 15, new Color(45, 60, 75));

    private static final Block[] BY_ID = new Block[values().length];

    static {
        for (Block b : values()) {
            if (b.id >= 0 && b.id < BY_ID.length) {
                BY_ID[b.id] = b;
            }
        }
    }

    /** Numeric id. */
    public final int id;
    /** Display name. */
    public final String name;
    /** Hardness. */
    public final double hardness;
    /** Tool type. */
    public final String toolType;
    /** Opaque flag. */
    public final boolean opaque;
    /** Collision flag. */
    public final boolean collidable;
    /** Light emitted. */
    public final int lightEmission;
    /** Light opacity. */
    public final int lightOpacity;
    /** Base color. */
    public final Color color;

    Block(int id, String name, double hardness, String toolType, boolean opaque, boolean collidable, int lightEmission, int lightOpacity, Color color) {
        this.id = id;
        this.name = name;
        this.hardness = hardness;
        this.toolType = toolType;
        this.opaque = opaque;
        this.collidable = collidable;
        this.lightEmission = lightEmission;
        this.lightOpacity = lightOpacity;
        this.color = color;
    }

    /**
     * Looks up a block by id.
     *
     * @param id block id
     * @return matching block or air
     */
    public static Block byId(int id) {
        return id >= 0 && id < BY_ID.length && BY_ID[id] != null ? BY_ID[id] : AIR;
    }
}

import java.io.File;

/**
 * Main game loop with fixed 20 TPS and capped 60 FPS.
 */
public class Game implements Runnable {
    /** Window. */
    public Window window;
    /** Input. */
    public final InputHandler input = new InputHandler();
    /** Camera. */
    public final Camera camera = new Camera();
    /** World. */
    public World world;
    /** Player. */
    public Player player;
    /** Physics. */
    public final PhysicsEngine physics = new PhysicsEngine();
    /** Renderer. */
    public final Renderer renderer = new Renderer();
    /** Entities. */
    public final EntityManager entities = new EntityManager();
    /** Particles. */
    public final ParticleSystem particles = new ParticleSystem();
    /** Sound. */
    public final SoundManager sound = new SoundManager();
    /** HUD. */
    public final HUD hud = new HUD();
    /** Inventory screen. */
    public final InventoryScreen inventoryScreen = new InventoryScreen();
    /** Crafting screen. */
    public final CraftingScreen craftingScreen = new CraftingScreen();
    /** Pause screen. */
    public final PauseScreen pauseScreen = new PauseScreen();
    /** Options data/screen. */
    public final OptionsScreen options = new OptionsScreen();
    /** Crafting recipes. */
    public final Crafting crafting = new Crafting();
    /** Raycaster. */
    public final Raycast raycast = new Raycast();
    /** Current screen. */
    public Screen screen = Screen.TITLE;
    /** Tick counter. */
    public long ticks;
    /** Current FPS. */
    public int fps;
    /** Current TPS. */
    public int tps;
    /** Debug flag. */
    public boolean showDebug = true;
    private boolean running;
    private Thread thread;
    private long lastBreakTick;
    private long lastPlaceTick;

    /**
     * Screen states.
     */
    public enum Screen {
        /** Title. */ TITLE,
        /** In game. */ GAME,
        /** Inventory. */ INVENTORY,
        /** Crafting. */ CRAFTING,
        /** Paused. */ PAUSE,
        /** Options. */ OPTIONS
    }

    /**
     * Starts the game.
     */
    public void start() {
        player = new Player(0.5, 90, 0.5);
        world = new World(System.currentTimeMillis(), new File("saves/World1"));
        player.respawn(world);
        camera.follow(player);
        window = new Window(this, input);
        window.show();
        running = true;
        thread = new Thread(this, "game");
        thread.start();
    }

    /**
     * Requests shutdown.
     */
    public void requestStop() {
        running = false;
    }

    /**
     * Runs the loop.
     */
    @Override
    public void run() {
        long last = System.nanoTime();
        double accumulator = 0;
        int frames = 0;
        int ticked = 0;
        long stat = System.currentTimeMillis();
        while (running) {
            long now = System.nanoTime();
            accumulator += (now - last) / 1_000_000_000.0;
            last = now;
            while (accumulator >= 1.0 / 20.0) {
                tick();
                accumulator -= 1.0 / 20.0;
                ticked++;
            }
            renderer.render(this);
            frames++;
            if (System.currentTimeMillis() - stat >= 1000) {
                fps = frames;
                tps = ticked;
                frames = 0;
                ticked = 0;
                stat += 1000;
            }
            long frameNanos = System.nanoTime() - now;
            long sleep = 16_666_666L - frameNanos;
            if (sleep > 0) {
                try {
                    Thread.sleep(sleep / 1_000_000L, (int) (sleep % 1_000_000L));
                } catch (InterruptedException ignored) {
                }
            }
        }
        world.save(player);
        window.frame.dispose();
        System.exit(0);
    }

    private void tick() {
        ticks++;
        input.tick();
        sound.setVolume(options.soundVolume);
        camera.fov = options.fov + (player != null && player.sprinting ? 10 : 0);
        handleGlobalInput();
        if (screen == Screen.GAME) {
            player.update(this);
            camera.follow(player);
            world.tick(player);
            entities.tick(this);
            particles.tick();
            interact();
        }
    }

    private void handleGlobalInput() {
        int slot = Window.consumeHotbarRequest();
        if (slot >= 0) player.hotbar.select(slot);
        int wheel = input.consumeWheel();
        if (wheel != 0) player.hotbar.scroll(wheel > 0 ? 1 : -1);
        if (screen == Screen.OPTIONS) {
            int optionKey = input.consumeOptionKey();
            if (optionKey != 0) options.key(optionKey);
        } else {
            input.consumeOptionKey();
        }
        if (screen == Screen.TITLE) {
            screen = Screen.GAME;
            input.setCaptured(true);
        }
        if (input.inventoryPressed) {
            input.inventoryPressed = false;
            screen = screen == Screen.INVENTORY ? Screen.GAME : Screen.INVENTORY;
            input.setCaptured(screen == Screen.GAME);
        }
        if (input.pausePressed) {
            input.pausePressed = false;
            if (screen == Screen.GAME) {
                screen = Screen.PAUSE;
                input.setCaptured(false);
            } else if (screen == Screen.OPTIONS) {
                screen = Screen.PAUSE;
                input.setCaptured(false);
            } else {
                screen = Screen.GAME;
                input.setCaptured(true);
            }
        }
        if (input.optionsPressed) {
            input.optionsPressed = false;
            if (screen == Screen.PAUSE) {
                screen = Screen.OPTIONS;
                input.setCaptured(false);
            }
        }
        if (input.debugPressed) {
            input.debugPressed = false;
            showDebug = !showDebug;
        }
        if (input.fullscreenPressed) {
            input.fullscreenPressed = false;
            window.toggleFullscreen();
        }
    }

    private void interact() {
        MathUtils.Vec3 origin = new MathUtils.Vec3(camera.x, camera.y, camera.z);
        RaycastResult hit = raycast.cast(world, origin, camera.forward(), 6.0);
        if (input.breaking && hit.hit && ticks - lastBreakTick > 5) {
            Block block = world.getBlock(hit.x, hit.y, hit.z);
            if (block != Block.BEDROCK) {
                world.setBlock(hit.x, hit.y, hit.z, Block.AIR);
                particles.blockBreak(hit.x, hit.y, hit.z, block);
                entities.add(new DropEntity(hit.x + 0.5, hit.y + 0.8, hit.z + 0.5, new BlockRegistry().dropFor(block)));
                sound.blockBreak();
                player.xp += 3;
                if (player.xp >= 100) {
                    player.xp = 0;
                    player.level++;
                }
            }
            lastBreakTick = ticks;
        }
        if (input.placing && hit.hit && ticks - lastPlaceTick > 5) {
            ItemStack stack = player.hotbar.selectedStack();
            if (!stack.isEmpty() && stack.item == Item.BLOCK && stack.block != null) {
                int x = hit.x + hit.nx;
                int y = hit.y + hit.ny;
                int z = hit.z + hit.nz;
                MathUtils.AABB box = new MathUtils.AABB(x, y, z, x + 1, y + 1, z + 1);
                if (!box.intersects(player.bounds())) {
                    world.setBlock(x, y, z, stack.block);
                    stack.count--;
                    if (stack.count <= 0) stack.item = Item.AIR;
                    sound.place();
                }
            }
            lastPlaceTick = ticks;
        }
    }
}

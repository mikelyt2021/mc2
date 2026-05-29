/**
 * Player physics, movement, health, hunger, and inventory.
 */
public class Player extends Entity {
    /** Yaw in radians. */
    public double yaw;
    /** Pitch in radians. */
    public double pitch;
    /** Inventory. */
    public final Inventory inventory = new Inventory();
    /** Hotbar. */
    public final Hotbar hotbar = new Hotbar(inventory);
    /** Health points. */
    public double health = 20;
    /** Hunger points. */
    public double hunger = 20;
    /** Air points. */
    public double air = 20;
    /** Experience points. */
    public int xp;
    /** Experience level. */
    public int level;
    /** Creative fly flag. */
    public boolean flying;
    /** Sprinting flag. */
    public boolean sprinting;
    private double fallStartY;

    /**
     * Creates a player.
     *
     * @param x x
     * @param y y
     * @param z z
     */
    public Player(double x, double y, double z) {
        super(x, y, z);
        fallStartY = y;
    }

    /**
     * Updates player controls and physics.
     *
     * @param game game
     */
    @Override
    public void update(Game game) {
        if (health <= 0 || y < -32) {
            respawn(game.world);
        }
        InputHandler input = game.input;
        yaw -= input.consumeMouseDX() * game.options.mouseSensitivity * 0.0025;
        pitch += input.consumeMouseDY() * game.options.mouseSensitivity * 0.0025;
        pitch = MathUtils.clamp(pitch, -1.54, 1.54);
        if (input.consumeFlyToggle()) {
            flying = !flying;
            vy = 0;
        }
        sprinting = input.sprint || input.doubleTapForward();
        double speed = (input.sneak ? 1.35 : 4.35) * (sprinting ? 1.3 : 1.0);
        if (flying) {
            speed = input.sprint ? 11 : 7;
        }
        double forward = (input.forward ? 1 : 0) - (input.back ? 1 : 0);
        double strafe = (input.right ? 1 : 0) - (input.left ? 1 : 0);
        double len = Math.sqrt(forward * forward + strafe * strafe);
        double targetVx = 0;
        double targetVz = 0;
        if (len > 0) {
            forward /= len;
            strafe /= len;
            double sy = Math.sin(yaw);
            double cy = Math.cos(yaw);
            targetVx = (-sy * forward + cy * strafe) * speed;
            targetVz = (cy * forward + sy * strafe) * speed;
        }
        double accel = onGround ? 0.55 : 0.12;
        vx += (targetVx - vx) * accel;
        vz += (targetVz - vz) * accel;
        if (flying) {
            vy = 0;
            if (input.jump) vy += speed;
            if (input.sneak) vy -= speed;
        } else {
            if (input.jump && onGround) {
                vy = 8.5;
                hunger = Math.max(0, hunger - 0.03);
                game.sound.jump();
            }
            vy = Math.max(vy - 32.0 / 20.0, -78);
        }
        boolean wasGround = onGround;
        game.physics.move(game.world, this, 1.0 / 20.0);
        if (!wasGround && onGround) {
            double fall = fallStartY - y;
            if (fall > 3 && !flying) {
                damage(fall - 3);
            }
        }
        if (onGround) {
            fallStartY = y;
        }
        Block in = game.world.getBlock(MathUtils.floor(x), MathUtils.floor(y + 0.9), MathUtils.floor(z));
        if (in == Block.WATER) {
            air = 20;
            vx *= 0.7;
            vz *= 0.7;
        } else if (in == Block.LAVA) {
            damage(4.0 / 20.0);
        }
        if (sprinting) {
            hunger = Math.max(0, hunger - 0.005);
        }
        if (hunger >= 18 && health < 20 && game.ticks % 80 == 0) {
            health = Math.min(20, health + 1);
        }
        if (health <= 0 || y < -32) {
            respawn(game.world);
        }
    }

    /**
     * Damages the player.
     *
     * @param amount damage
     */
    @Override
    public void damage(double amount) {
        health -= amount;
    }

    /**
     * Respawns the player safely above the world spawn.
     *
     * @param world world
     */
    public void respawn(World world) {
        x = 0.5;
        z = 0.5;
        y = world.surfaceHeight(0, 0) + 2.0;
        vx = 0;
        vy = 0;
        vz = 0;
        health = 20;
        air = 20;
        onGround = false;
        fallStartY = y;
    }
}

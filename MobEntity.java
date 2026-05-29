/**
 * Base mob with health and AI state machine.
 */
public class MobEntity extends Entity {
    /** AI states. */
    public enum State {
        /** Idle. */ IDLE,
        /** Wandering. */ WANDER,
        /** Alert. */ ALERT,
        /** Chasing. */ CHASE,
        /** Attacking. */ ATTACK,
        /** Fleeing. */ FLEE
    }

    /** Health. */
    public double health;
    /** AI state. */
    public State state = State.IDLE;
    /** AI timer. */
    public int aiTimer;

    /**
     * Creates a mob.
     *
     * @param x x
     * @param y y
     * @param z z
     * @param health health
     */
    public MobEntity(double x, double y, double z, double health) {
        super(x, y, z);
        this.health = health;
    }

    /**
     * Updates mob AI.
     *
     * @param game game
     */
    @Override
    public void update(Game game) {
        double dx = game.player.x - x;
        double dz = game.player.z - z;
        double d = Math.sqrt(dx * dx + dz * dz);
        if (d < 12) state = State.CHASE;
        if (state == State.CHASE && d > 0.2) {
            vx += dx / d * 0.08;
            vz += dz / d * 0.08;
        } else if (++aiTimer % 80 == 0) {
            vx = Math.sin(aiTimer * 1.7) * 0.6;
            vz = Math.cos(aiTimer * 1.3) * 0.6;
            state = State.WANDER;
        }
        vx *= 0.86;
        vz *= 0.86;
        super.update(game);
    }

    /**
     * Damages the mob.
     *
     * @param amount damage
     */
    @Override
    public void damage(double amount) {
        health -= amount;
        if (health <= 0) {
            alive = false;
        }
    }
}

/**
 * Entry point for Mineclone.
 */
public final class Main {
    private Main() {
    }

    /**
     * Launches the game window.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}

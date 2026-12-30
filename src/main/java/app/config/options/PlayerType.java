package app.config.options;

/**
 * The type of players that can play
 */
public enum PlayerType {
    HUMAN,
    BOT;

    // string formatting
    @Override
    public String toString() {
        return name().charAt(0)
                + name().substring(1).toLowerCase();
    }
}
package app.config.options;

/**
 * Enum of playable game modes.
 */
public enum GameMode {
    /** Local */
    LOCAL,
    /** Online */
    ONLINE,
    /** Tournament */
    TOURNAMENT;

    // string formatting
    @Override
    public String toString() {
        return name().charAt(0)
                + name().substring(1).toLowerCase();
    }
}
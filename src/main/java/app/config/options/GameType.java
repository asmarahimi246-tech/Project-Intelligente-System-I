package app.config.options;

/**
 * Enum for the playable games
 * 
 * Makes GameFramework and menus easier
 */
public enum GameType {
    REVERSI,
    TIC_TAC_TOE;

    // string formatting
    @Override
    public String toString() {
        String formatted = name().toLowerCase().replace("_", " ");
        return formatted.substring(0, 1).toUpperCase()
                + formatted.substring(1);
    }
}
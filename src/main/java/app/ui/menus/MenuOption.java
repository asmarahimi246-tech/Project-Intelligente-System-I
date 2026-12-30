package app.ui.menus;

/**
 * All the possible menu options
 */
public enum MenuOption {
    // global commands
    EXIT,
    PLAY,
    BACK,
    MAIN,

    // game mode commands
    LOCAL,
    ONLINE,

    // player type commands
    BOT,
    HUMAN,

    // when an error occurs
    INVALID,

    // game setup commands
    CONFIRM,
    RESET,

    // game move command
    MOVE,

    // forfeit game command
    FORFEIT,

    // start game building command
    START,

    // show settings command
    SETTINGS,

    // set game type command
    REVERSI,
    TIC_TAC_TOE;
}
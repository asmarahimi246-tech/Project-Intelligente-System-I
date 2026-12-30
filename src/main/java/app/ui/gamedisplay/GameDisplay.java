package app.ui.gamedisplay;

public interface GameDisplay {

    void showBoard(String board);

    void showPrompt(String prompt);

    void showMessage(String message);

    void showError(String error);
}
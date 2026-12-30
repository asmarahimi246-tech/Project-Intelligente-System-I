package app.ui.gamedisplay;

public class CLIDisplay implements GameDisplay {

    @Override
    public void showBoard(String board) {
        System.out.println(board);
    }

    @Override
    public void showPrompt(String prompt) {
        System.out.print(prompt);
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showError(String error) {
        System.out.println("Error: " + error);
    }
}
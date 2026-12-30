package app.ui.gamedisplay;

import javax.swing.*;

public class GUIDisplay implements GameDisplay {

    private final JLabel messageLabel;
    private final JTextArea boardArea;

    public GUIDisplay(JLabel messageLabel, JTextArea boardArea) {
        this.messageLabel = messageLabel;
        this.boardArea = boardArea;
    }

    @Override
    public void showBoard(String board) {
        SwingUtilities.invokeLater(() ->
                boardArea.setText(board)
        );
    }

    @Override
    public void showPrompt(String prompt) {
        showMessage(prompt);
    }

    @Override
    public void showMessage(String message) {
        SwingUtilities.invokeLater(() ->
                messageLabel.setText(message)
        );
    }

    @Override
    public void showError(String error) {
        showMessage("Error: " + error);
    }
}
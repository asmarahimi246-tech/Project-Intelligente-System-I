package app.games.reversi;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.ArrayList;
import java.util.Scanner;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.SwingUtilities;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import app.App;
import app.games.framework.game.mathComponents.Vector2;
import app.games.reversi.model.ReversiMove;
import app.games.reversi.players.OnlineOpponent;
import app.uiPages.context.Page;
import app.util.Config;
import app.util.ScannerSingleton;
import app.util.cliInputFields.CLIIntegerField;
import app.games.framework.components.Board;
import app.games.framework.components.Tile;
import app.games.framework.game.Game;
import app.games.framework.game.GamePage;
import app.games.framework.game.GameState;
import app.games.framework.player.Player;


/**
 * ReversiPage
 */
public class ReversiPage extends Page implements GamePage {
    private ReversiGame game;
    private final JLabel scoreLabel = new JLabel();
    private final JButton[][] buttons = new JButton[8][8];
    private final BlockingQueue<ReversiMove> moves = new ArrayBlockingQueue<>(1);

    private boolean acceptingMoves = false;

    @Override
    public void createSwingUi() {
        removeAll();
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(8, 8));

        for (int i = 0; i < 8 * 8; i++) {
            JButton button = new JButton();
            button.setBackground(new Color(0, 120, 0)); // Green board for now
            button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            button.setFont(new Font("Arial", Font.BOLD, 120));

            final int row = i / 8;
            final int col = i % 8;

            buttons[row][col] = button;

            Board board = game.model.getBoard();
            Player current = game.model.getCurrentPlayer();

            if (!(current instanceof OnlineOpponent)) {
                ArrayList<Tile> valid = board.getValidTilesToPlaceOn(current);

                if (valid.contains(board.getByPos(new Vector2(row, col)))) {

                    button.setBackground(new Color(50, 170, 50));

                    button.addActionListener(event -> {
                        if (!acceptingMoves) {
                            return;
                        }

                        acceptingMoves = false;
                        refreshBoard();

                        moves.offer(new ReversiMove(new Vector2(row, col)));
                    });
                }
            }

            boardPanel.add(button);
        }

        scoreLabel.setFont(new Font("Arial", Font.BOLD, 32));
        add(scoreLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        refreshBoard();
    }

    /**
     * refresh board
     */
    private void refreshBoard() {
        Board board = game.model.getBoard();
        int black = 0;
        int white = 0;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Player owner = board.getByPos(new Vector2(row, col)).getOwner();

                if (owner == null) {
                    buttons[row][col].setText("");
                } else {
                    Color color = getColor(owner);
                    buttons[row][col].setText("\u25CF"); // For the dot ●
                    buttons[row][col].setForeground(color);

                    if (color == Color.BLACK) {
                        black++;
                    } else {
                        white++;
                    }
                }
            }
        }

        scoreLabel.setText("Black: " + black + "   White: " + white);
    }

    /**
     * Get the player's color
     *
     * @param owner the player that owns the square
     * @return black for the first player, white for the second player
     */
    private Color getColor(Player owner) {
        if (game.getSymbol(owner).equals("B")) {
            return Color.BLACK;
        }
        return Color.WHITE;
    }

    /**
     * Prints a board
     *
     * @param board board
     */
    public void printBoard(Board board) {
        Player current = game.model.getCurrentPlayer();

        ArrayList<Tile> validTiles =
                board.getValidTilesToPlaceOn(current);

        System.out.println("Geldige zetten zijn gemarkeerd met *");

        for (int row = 0; row < 8; row++) {

            for (int col = 0; col < 8; col++) {

                Tile tile = board.getByPos(new Vector2(row, col));
                Player owner = tile.getOwner();

                if (col != 0) {
                    System.out.print("|");
                }

                if (owner == null) {

                    int id = row * 8 + col + 1;

                    if (validTiles.contains(tile)) {
                        System.out.printf("%2d*", id);
                    } else {
                        System.out.printf("%3d", id);
                    }

                } else {
                    System.out.printf(" %s ", game.getSymbol(owner));
                }
            }

            System.out.println();
        }
    }

    /**
     * show result
     *
     * @param message the message to show
     */
    public void showResult(String message) {
        if (!Config.SWING_SUPPORTED) {
            System.out.println(message);
            Board board = game.model.getBoard();
            printBoard(board);
            return;
        }

        SwingUtilities.invokeLater(() -> {
            acceptingMoves = false;
            refreshBoard();
            JOptionPane.showMessageDialog(App.getApplicationFrame(), message);
        });

    }

    @Override
    public void createCLI() {
        System.out.println();
        System.out.println("=== Reversi ===");
        System.out.println("the board looks like this");
        Board board = game.model.getBoard();
        printBoard(board);

        String name = game.model.getCurrentPlayer().getName();
        System.out.println("its your turn " + name);
        System.out.println("* = geldige zet");
    }

    /**
     * sets the game
     *
     * @param game
     */
    @Override
    public void setGame(Game game) {
        this.game = (ReversiGame) game;
    }

    /**
     * Requests a move from the page
     *
     * @return the move
     */
    public ReversiMove requestMove() {

        if (!Config.SWING_SUPPORTED) {
            return cliInput();
        }

        SwingUtilities.invokeLater(() -> {
            acceptingMoves = true;
            refreshBoard();
        });

        try {
            return moves.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            game.state = GameState.forfeited(game.model.getCurrentPlayer());
            throw new IllegalStateException("Waiting for a move was interrupted", e);
        }
    }

    /**
     * Gets input from the CLI
     *
     * @return a reversiMove
     */

    private ReversiMove cliInput() {

        Board board = game.model.getBoard();
        Player current = game.model.getCurrentPlayer();

        // Haal alle geldige zetten op
        ArrayList<Tile> valid = board.getValidTilesToPlaceOn(current);

        // Toon het bord met geldige zetten
        System.out.println();
        System.out.println("Geldige zetten zijn gemarkeerd met *");
        System.out.println();

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                Tile tile = board.getByPos(new Vector2(row, col));
                Player owner = tile.getOwner();

                if (col != 0) {
                    System.out.print("|");
                }

                if (owner == null) {
                    int id = row * 8 + col + 1;

                    if (valid.contains(tile)) {
                        System.out.printf("%2d*", id);
                    } else {
                        System.out.printf("%3d", id);
                    }

                } else {
                    System.out.printf(" %s ", game.getSymbol(owner));
                }
            }

            System.out.println();
        }

        // Toon de geldige nummers
        System.out.println();
        System.out.println("Je geldige zetten zijn:");

        for (Tile tile : valid) {
            Vector2 position = tile.getPosition();

            int number = position.x() * 8 + position.y() + 1;

            System.out.print(number + " ");
        }

        System.out.println();

        // Vraag invoer totdat een geldige zet wordt gekozen
        Scanner scanner = ScannerSingleton.getInstance();

        while (true) {

            System.out.println("Geef een geldig nummer (1-64):");

            CLIIntegerField xfield = new CLIIntegerField.Builder(
                    scanner,
                    "Ongeldige invoer. Probeer opnieuw."
            )
                    .max(64)
                    .min(1)
                    .defaultInput(1)
                    .build();

            int number = xfield.getInput();

            int index = number - 1;
            int row = index / 8;
            int col = index % 8;

            Tile selectedTile = board.getByPos(new Vector2(row, col));

            if (valid.contains(selectedTile)) {
                return new ReversiMove(new Vector2(row, col));
            }

            System.out.println("Deze zet is niet geldig. Kies een gemarkeerde positie.");
        }
    }

}
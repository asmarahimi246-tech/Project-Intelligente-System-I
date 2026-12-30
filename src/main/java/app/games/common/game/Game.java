package app.games.common.game;

import app.games.common.player.Player;

import java.util.List;
import java.util.Random;

/**
 * A runnable game
 */
public class Game implements Runnable {
    private final GameController controller;
    private final GameView view;
    private final GameModel model;
    private final List<Player> players;
    private Player currentPlayer;
    private char[] board;
    private Player winner;

    private volatile GameState state;
    private volatile boolean running;

    /**
     * Makes a game
     * 
     * @param controller the controller for the game
     * @param players the players playing the game
     */
    public Game(GameController controller,
                List<Player> players) {
        this.controller = controller;
        this.players = players;
        this.model = controller.model;
        this.view = controller.view;
        this.board = model.getBoard().board();
        this.state = READY;
    }

    @Override
    public void run() {
        try {
            running = true;
            state = IN_PROGRESS;

            play();

            if (running) {
                state = FINISHED;
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            state = CANCELLED;

        } catch (Exception e) {
            e.printStackTrace();
            state = CRASH;

        } finally {
            running = false;
        }
    }

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }

    /**
     * Plays a game
     */
    private void play() {
        setPlayerNames();
        char currentSymbol;
        int counter = 0;

        view.displayBoard(board);
        currentPlayer = players.get(new Random().nextInt(players.size()));


        while (running && !Thread.currentThread().isInterrupted()) {

            for (Player player : players) {

                if (model.isGameOver()) {
                    model.setResult(GameResult.WIN);
                    winner = currentPlayer;
                    view.displayGameResult(model.getResult(), winner);
                    return;
                }

                if (player != currentPlayer) {
                    currentPlayer = player;
                }

                controller.turn(currentPlayer, counter);
                counter++;
            }
        }
    }

    /**
     * Sets the name of the players
     */
    private void setPlayerNames() {
        int playerNr = 1;
        view.displayMessage("\nNames are not case sensitive and must be unique\n");
        for (Player player : players) {

            if (player.getName() == null) {

                view.displayPrompt("Player " + playerNr + ", Please enter your name: ");
                player.setName();

                if (playerNr == 2) {
                    view.displayMessage("");
                }

                playerNr++;
            }
        }
    }

    /**
     * Gets the name of the game
     * 
     * @return the name
     */
    public String getGameName() {
        String toReturn = controller.toString();
        toReturn = toReturn.substring(0,toReturn.length()-10);
        return toReturn;
    }

    /**
     * Gets the view of the game 
     * 
     * @return the view
     */
    public GameView getView() {
        return view;
    }

    public GameState getState() {
        return state;
    }

    /**
     * Gets the name of the game
     *
     * @return the name
     */
    @Override
    public String toString() {
        return controller.toString();
    }

    public void setState(GameState gameState) {
        this.state = gameState;
    }

    public List<Player> getPlayers() {
        return players;
    }
}
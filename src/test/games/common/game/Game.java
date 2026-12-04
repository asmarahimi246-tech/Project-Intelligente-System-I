package test.games.common.game;

import org.jetbrains.annotations.NotNull;
import test.games.common.player.Player;

import java.util.List;

public class Game {
    private final GameController controller;
    private final GameView view;
    private final GameModel model;
    private final List<Player> players;
    private char[] board;
    private char[] currentBoard;
    private Player winner;

    public Game(@NotNull GameController controller,
                List<Player> players) {
        this.controller = controller;
        this.players = players;
        this.model = controller.model;
        this.view = controller.view;
        this.board = model.getBoard().board();
    }

    public void play() {
        view.displayBoard(board);

        while (!model.isGameOver()) {
            for (Player player : players) {

                controller.turn(player);

                if (model.isWinner(player)) {
                    model.setResult(GameResult.WIN);
                    winner = player;
                }
            }
        }
        view.displayGameResult(model.getResult(), winner);
    }
}
//
//private final GameController controller;
//private final List<Player> players;
//private Player p1;
//private Player p2;
//private boolean running;
//
//public Game(GameController controller,
//            List<Player> players) {
//    this.controller = controller;
//    this.players = players;
//    setPlayers();
//    this.p1 = getPlayer1();
//    this.p2 = getPlayer2();
//}
//
//public Player getPlayer1() {
//    return p1;
//}
//
//public Player getPlayer2() {
//    return p2;
//}
//
//public GameController getController() {
//    return controller;
//}
//
//private void setPlayers() {
//    p1 = players.getFirst();
//    p2 = players.getLast();
//}
//
//public boolean isRunning() {
//    return running;
//}
//
//private void endGame() {
//    running = false;
//}
//
//public void playGame() {
//    while (running) {
//        controller.play();
//    }
//    endGame();
//}
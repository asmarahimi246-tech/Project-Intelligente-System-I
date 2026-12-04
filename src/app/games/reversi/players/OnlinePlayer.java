package app.games.reversi.players;

import java.util.ArrayList;

import javax.naming.TimeLimitExceededException;

import app.games.framework.components.Tile;
import app.games.framework.game.Game;
import app.games.framework.game.GameState;
import app.games.framework.move.MoveSrategy;
import app.games.framework.player.Player;
import app.games.framework.player.PlayerState;
import app.games.reversi.ReversiGame;
import app.games.reversi.model.ReversiBoard;
import app.games.reversi.model.ReversiMove;
import app.network.Client;
import app.network.MessageAddon;
import app.network.MessageSubtype;
import app.util.Logger;

/**
 * OnlinePlayer
 */
public class OnlinePlayer extends Player {
    private Client client; // the client is always shared with the remote

    /**
     * Makes an online player
     * 
     * @param strategy the strategy to use for making a move
     * @param client the client it uses to connect to the server
     */
    public OnlinePlayer(MoveSrategy strategy, Client client) {
        super();
        this.strategy = strategy;
        this.client = client;
        super.state = PlayerState.INITIALIZED;
    }

    @Override
    public void doMove(Game game) {
        // wait for a move
        try {
            client.getSvrMessageBySubTypeAndOptionalAddon(MessageSubtype.GAME, MessageAddon.YOURTURN, game.turnLimit);

            // get the move using the selected strategy
            //TODO: scan terminal here
            ReversiGame reversiGame = (ReversiGame) game;

            ReversiBoard board = reversiGame.model.getBoard();
            ArrayList<Tile> valid = board.getValidTilesToPlaceOn(this);

            ReversiMove move = (ReversiMove) strategy.getMove(
                    reversiGame.model.getBoard(),
                    this
                );

            while (!valid.contains(board.getByPos(move.position()))) {
                move = (ReversiMove) strategy.getMove(
                        reversiGame.model.getBoard(),
                        this
                    );
            }


            // send move
            if (valid.contains(board.getByPos(move.position()))) {
                // convert Reversi position to server position
                //Rversi board contains 8 row and 8 columns
                int serverMove = move.position().x() * 8 + move.position().y();

                //send the move
                client.sendCommand("move " + serverMove);
                Logger.logDebug("Reversi move sent: " + serverMove);
                //TODO: go from move to server move
                //int serverMove =
                //client.sendCommand("move " + serverMove);
            }

            // process the move
            game.procesMove(move);

            super.state = PlayerState.EXECUTED_TURN;
        } catch (TimeLimitExceededException e) {
            Logger.logDebug("Player did not give a move in time");
            game.state = GameState.forfeited(this);
        }
    }
}
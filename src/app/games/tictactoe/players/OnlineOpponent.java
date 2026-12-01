package app.games.tictactoe.players;

import javax.naming.TimeLimitExceededException;

import app.games.framework.exceptions.MatchNotFoundException;
import app.games.framework.exceptions.TurnLimitExceededException;
import app.games.framework.game.Game;
import app.games.framework.game.GameState;
import app.games.framework.game.mathComponents.Vector2;
import app.games.framework.player.Player;
import app.games.framework.player.PlayerState;
import app.games.tictactoe.model.TicTacToeMove;
import app.network.Client;
import app.network.MessageAddon;
import app.network.MessageSubtype;
import app.network.ServerMessage;
import app.util.Config;
import app.util.Logger;
import app.games.reversi.model.ReversiMove;
/**
 * OnlineOpponent
 * 
 * This player represents the opponent in an online game
 * 
 * Its here to read what the opponent does from the server
 */
public class OnlineOpponent extends Player {
    private Client client; // the client is shared with players
    private boolean isFirst;

    /**
     * Makes a remote player
     * 
     * @param client the server connection to use
     */
    public OnlineOpponent(Client client) {
        this.client = client;
    }

    /**
     * Logs into the server
     * 
     * @throws MatchNotFoundException
     */
    public void waitForMatch() throws MatchNotFoundException {
        try {
            ServerMessage msg = client.getSvrMessageBySubTypeAndOptionalAddon(
                    MessageSubtype.GAME,
                    MessageAddon.MATCH,
                    Config.MATCH_TIMEOUT
            );

            if (msg == null) {
                throw new MatchNotFoundException();
            }

            // The name of the remote opponent.
            super.name = msg.getGameDetails().get("OPPONENT");

            String toMove = msg.getGameDetails().get("PLAYERTOMOVE");

            Logger.logDebug("MY CLIENT NAME = " + client.getName());
            Logger.logDebug("OPPONENT NAME = " + super.name);
            Logger.logDebug("PLAYER TO MOVE = " + toMove);

            // Determine who starts.
            isFirst = toMove != null
                    && toMove.equalsIgnoreCase(super.name);

            Logger.logDebug(
                    isFirst ? "Opponent starts" : "Player starts"
            );

            super.state = PlayerState.INITIALIZED;

        } catch (TimeLimitExceededException e) {
            throw new MatchNotFoundException();
        }
    }

    @Override
    public void doMove(Game game) {
        Logger.logDebug("OPPONENT MOVE STARTED");
        Logger.logDebug("EXPECTED OPPONENT = " + super.name);
        Logger.logDebug("TURN LIMIT = " + game.turnLimit);

        try {
            long deadline = System.currentTimeMillis() + game.turnLimit;

            ServerMessage msg;

            while (true) {
                long remaining = deadline - System.currentTimeMillis();

                Logger.logDebug("WAITING FOR MOVE, REMAINING = " + remaining);

                if (remaining <= 0) {
                    throw new TimeLimitExceededException();
                }

                msg = client.getSvrMessageBySubTypeAndOptionalAddon(
                        MessageSubtype.GAME,
                        MessageAddon.MOVE,
                        remaining
                );

                Logger.logDebug("RECEIVED MESSAGE = " + msg);

                if (msg == null) {
                    throw new TimeLimitExceededException();
                }

                String player = msg.getGameDetails().get("PLAYER");

                Logger.logDebug("RECEIVED PLAYER = " + player);

                if (player != null && player.equalsIgnoreCase(super.name)) {
                    break;
                }
            }

            int serverMove = Integer.parseInt(
                    msg.getGameDetails().get("MOVE")
            );

            ReversiMove move = new ReversiMove(
                    new Vector2(serverMove / 8, serverMove % 8)
            );

            Logger.logDebug("PROCESSING OPPONENT MOVE");

            game.procesMove(move);

        } catch (TimeLimitExceededException e) {
            Logger.logDebug("Opponent did not give a move in time");
            game.state = GameState.forfeited(this);
        }

        super.state = PlayerState.EXECUTED_TURN;
    }


    /**
     * Checks if this player is first to move
     * 
     * @return true if first to move
     */
    public boolean isFirst() {
        return isFirst;
    }
}
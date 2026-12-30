package app.network;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.naming.TimeLimitExceededException;

import app.util.Config;
import app.util.Logger;
import app.util.NameGenerator;

/**
 * Client
 * 
 * AI usage:
 * Made with help from a lot of youtube videos and explanations from deepai
 * 
 * TODO: better sources
 * TODO: look at interupts
 */
public class Client {
    private final AtomicBoolean closing = new AtomicBoolean(false);
    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;
    private ServerListener listener;
    private String name = null;
    private final Object messageMonitor = new Object();
    private final Map<String, ServerMessage> map = new LinkedHashMap<>();

    /**
     * Subscribes to the game
     * 
     * @param game the name of the game to subscribe to
     */
    public void subscribe(String game) {
        sendCommand("subscribe " + game);
    }


    /**
     * Constructor
     * 
     * Makes a new client
     * 
     * @param socket the socket
     * @throws IOException an exception
     */
    public Client(Socket socket) throws IOException {
        this.socket = socket;
        connectToServer();
    }

    /**
     * connects to a server
     */
    private void connectToServer() throws IOException{
        // make writers
        writer = new PrintWriter(this.socket.getOutputStream(), true);
        reader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));

        // still dont exactly know how concurent linked queue works i do know that its a thread save queue
        // make server listen with a lambda function
        LinkedBlockingQueue<ServerMessage> okQueue = new LinkedBlockingQueue<>();
        LinkedBlockingQueue<ServerMessage> svrList = new LinkedBlockingQueue<>();
        this.listener = new ServerListener(reader, okQueue, svrList, () -> closing.get(), messageMonitor);

        //place it on a thread and start it
        Thread thread = new Thread(listener, "lister thread");
        thread.start();
    }

    /**
     * writes a command to the server
     * 
     * @param command the command
     * 
     * @return true if succesfull
     */
    public synchronized boolean sendCommand(String command) {
        Logger.logDebug("sending " + command);
        if (!connected()) {
            return false;
        }
        writer.println(command);
        return isOk();
    }

    /**
     * checks if the client is ok or if theres an error
     * 
     * @return true if its ok
     */
    public boolean isOk() {
        try {
<<<<<<< HEAD
            if (listener.isError()) {
                Logger.logErr("Error received from server");
                throw new InterruptedException();
            }
            if (listener.okQueue.poll(Config.DEFAULT_TIMEOUT, TimeUnit.MILLISECONDS) != null) {
                ok = true;
=======
            ServerMessage reply = listener.okQueue.poll(6, TimeUnit.SECONDS);
            if (reply != null) {
                return reply.getType() == MessageType.OK;
>>>>>>> 29ed093 (LoginPage Added)
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        close();
        return false;
    }

    /**
     * gets the next svr message by the subtype and optional addon
     * 
     * @param subtype the message subtype
     * @param addon the message addon
     * @param timeout max amount of time to wait in miliseconds
     * @return the message
     * @throws TimeLimitExceededException an exception when the time limit is reached
     */
    public ServerMessage getSvrMessageBySubTypeAndOptionalAddon(MessageSubtype subtype, MessageAddon addon, long timeout) throws TimeLimitExceededException {
        ServerMessage toReturn = null;
        long deadline = System.currentTimeMillis() + timeout;

        try {
            if (listener.isError()) {
                Logger.logErr("Error received from server");
                throw new InterruptedException();
            }
            
            synchronized (messageMonitor) {
                while (connected()) {
                    if (System.currentTimeMillis() >= deadline) {
                        throw new TimeLimitExceededException(subtype.name() + " " + addon + " was not found within the specified time");
                    }

                    for (ServerMessage message : listener.svrQueue) {
                        // check if the subtype is correct
                        if (message.getSubtype() == subtype) {
                            // check for addon
                            if (message.getAddon() == addon || addon == null) {
                                toReturn = message;
                                listener.svrQueue.remove(message);
                                return toReturn;
                            }
                        }
                    }
                    Long remaining = deadline - System.currentTimeMillis();

                    // wait for the listener to receive a message
                    if (remaining > 0) {
                        messageMonitor.wait(remaining);
                    }
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return toReturn;
        }

        return toReturn;
    }

    /**
     * closes the socket
     * 
     */
    public void close() {
        try {
            // this should also automaticly closes the listener
            if (closing.getAndSet(true)) {
                return;
            }

            // skiping the wait we dont care about an OK when closing
            writer.println("bye");
            socket.close();
        } catch (IOException e) {
            Logger.logErr("client crashed while closing", e);
        }
    }

    /**
     * Generats a unique name
     */
    public void generateUniqueName() {
        Logger.logDebug("get playerlist");
        sendCommand("get playerlist");
        Logger.logDebug("playerlist");
        ServerMessage msg;
        try {
            msg = getSvrMessageBySubTypeAndOptionalAddon(MessageSubtype.PLAYERLIST, null, Integer.MAX_VALUE);
            ArrayList<String> playerlist = msg.getListDetails();
            NameGenerator nameGenerator = new NameGenerator();
            name = nameGenerator.getName();

            // check if the random name is taken
            // if so, generate a new one
            // if not the name is unique and can be returned
            while (playerlist.contains(name)) {
                name = nameGenerator.getName();
            }
        } catch (TimeLimitExceededException e) {
            Logger.logErr("no player list found", e);
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Logs into the server
     * 
     * @return true if succesfull
     */
    public boolean login() {
        Logger.logDebug("Logging in as " + name);
        return sendCommand("login " + name);
    }

    /**
     *
     *
     * @return
     */
    public boolean connected() {
        return !closing.get() && !listener.isError();
    }

    public boolean challenge(String player, String game) {
        return sendCommand("challenge " + player + " " + game);
    }

    public boolean acceptChallenge(String challengeNumber) {
        return sendCommand("challenge accept " + challengeNumber);
    }

    public ArrayList<String> getOnlinePlayers()
            throws TimeLimitExceededException {

        if (!sendCommand("get playerlist")) {
            throw new IllegalStateException("Could not retrieve player list");
        }

        ServerMessage message = getSvrMessageBySubTypeAndOptionalAddon(MessageSubtype.PLAYERLIST, null, 5000);
        if (message == null) {
            throw new IllegalStateException(
                    "Connection lost"
            );
        }
        ArrayList<String> players = new ArrayList<>(message.getListDetails());
        players.removeIf(player -> player.isBlank() || player.equalsIgnoreCase(name));
        return players;
    }

    public boolean hasMatch() {
        return listener.svrQueue.stream().anyMatch(message -> message.getAddon() == MessageAddon.MATCH);
    }

    public boolean hasChallengeMatch(String game) {
        synchronized (messageMonitor) {
            List<ServerMessage> previousGameEvents = new ArrayList<>();
            for (ServerMessage message : listener.svrQueue) {
                if (message.getAddon() == MessageAddon.MATCH) {
                    if (!game.equalsIgnoreCase(message.getDetailValue("GAMETYPE"))) {
                        return false;
                    }
                    // Old move and result events belong to the previous match.
                    listener.svrQueue.removeAll(previousGameEvents);
                    return true;
                }

                if (message.getSubtype() == MessageSubtype.GAME
                        && message.getAddon() != MessageAddon.CHALLENGE
                        && message.getAddon() != MessageAddon.CANCELLED) {
                    previousGameEvents.add(message);
                }
            }
            return false;
        }
    }

    public List<ServerMessage> getInvitations(String game) {
        synchronized (messageMonitor) {
            ServerMessage event;
            while ((event = pollInvitation()) != null) {
                String number = event.getDetailValue("CHALLENGENUMBER");
                if (number == null) {
                    continue;
                }

                if (event.getAddon() == MessageAddon.CANCELLED) {
                    map.remove(number);
                } else {
                    map.put(number, event);
                }
            }

            List<ServerMessage> matching = new ArrayList<>();
            for (ServerMessage invitation : map.values()) {
                if (game.equalsIgnoreCase(invitation.getDetailValue("GAMETYPE"))) {
                    matching.add(invitation);
                }
            }
            return matching;
        }
    }

    public void forgetInvitation(String number) {
        synchronized (messageMonitor) {
            map.remove(number);
        }
    }

    public ServerMessage pollInvitation() {
        for (ServerMessage message : listener.svrQueue) {
            if (message.getAddon() == MessageAddon.CHALLENGE || message.getAddon() == MessageAddon.CANCELLED) {
                if (listener.svrQueue.remove(message)) {
                    return message;
                }
            }
        }
        return null;
    }

    /**
     * Gets the name
     * 
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name
     * 
     * @param name the name to set it to
     */
    public void setName(String name) {
        this.name = name;
    }
}
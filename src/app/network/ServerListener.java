package app.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.function.BooleanSupplier;

import app.util.Logger;

/**
 * Client
 * 
 * 
 * AI usage:
 * Made with help from a lot of youtube videos and explenations from deepai
 * 
 * 
 * TODO: better sources
 * Sources: 
 * synchronizedLinkedList: https://stackoverflow.com/questions/11360401/java-synchronized-list,
 *                         https://www.w3schools.com/java/java_linkedlist.asp,
 *                         https://www.baeldung.com/java-queue-linkedblocking-concurrentlinked
 *       Use: to make the messages accesable from a different thread
 */
public class ServerListener implements Runnable {
    private volatile boolean errorFlag = false;
    //TODO: wait for ok
    public final LinkedBlockingQueue<ServerMessage> okQueue;
    public final LinkedBlockingQueue<ServerMessage> svrQueue;
    private final BooleanSupplier clientClosing;
    private BufferedReader reader;
    private String rawMessage;
    private final MessageHandler handler;
    private Object messageMonitor = null;

    /**
     * A server listener listens to the server and sorts answers into queues
     * 
     * @param reader reader
     * @param okQueue okQueue
     * @param svrQueue svrQueue
     * @param clientClosing if the client us closing
     * @param messageMonitor the monitor of the thread 
     */
    public ServerListener(BufferedReader reader, LinkedBlockingQueue<ServerMessage> okQueue, LinkedBlockingQueue<ServerMessage> svrQueue, BooleanSupplier clientClosing, Object messageMonitor) {
        this.reader = reader;
        this.okQueue = okQueue;
        this.svrQueue = svrQueue;
        this.clientClosing = clientClosing;
        this.handler = new MessageHandler();
        this.messageMonitor = messageMonitor;
    }

    /**    (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    @Override
    public void run() {
        Logger.logDebug("ServerListener started");

        try {
            while (!clientClosing.getAsBoolean() && (rawMessage = reader.readLine()) != null) {
                System.out.println("SERVER: " + rawMessage);
                if (!rawMessage.startsWith("OK") && !rawMessage.startsWith("ERR") && !rawMessage.startsWith("SVR")) {
                    Logger.logDebug("Ignoring message: " + rawMessage);
                    continue;
                }
                ServerMessage message = handler.handleMessage(rawMessage);
                Logger.logDebug(rawMessage);

<<<<<<< HEAD
                // sort by type
                if (message.getType() == MessageType.ERR) {
                    Logger.logErr("error from server" + rawMessage);
                    errorFlag = true;
                    synchronized (messageMonitor) {
                        messageMonitor.notifyAll();
                    }
                } else if (message.getType() == MessageType.OK) {
=======
                // Command responses
                if (message.getType() == MessageType.OK || message.getType() == MessageType.ERR) {
>>>>>>> 29ed093 (LoginPage Added)
                    okQueue.add(message);
                } else if (message.getType() == MessageType.SVR) {

                    // Server events
                    synchronized (messageMonitor) {
                        svrQueue.add(message);
                        messageMonitor.notifyAll();
                    }
                }
            }
        } catch (IOException e) {
            if (!clientClosing.getAsBoolean()) {
                Logger.logDebug("Server connection lost");
            }
        } finally {
            errorFlag = true;
            okQueue.offer(new ServerMessage(MessageType.ERR, "Connection closed"));
            synchronized (messageMonitor) {
                messageMonitor.notifyAll();
            }
        }
        Logger.logDebug("Closing server connection");
    }

    /**
     * check for error
     * 
     * @return true if there is an error
     */
    public boolean isError() {
        return errorFlag;
    }
}
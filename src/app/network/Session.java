package app.network;

public final class Session {
    private static volatile Client current;

    private Session() {}

    public static boolean online() {
        return current != null;
    }

    public static Client client() {
        return current;
    }

    public static boolean expired() {
        return online() && !current.connected();
    }

    public static void start(Client client) {
        current = client;
    }

    public static void logout() {
        if (current != null) {
            current.close();
        }
        current = null;
    }
}

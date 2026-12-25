package uz.nchat.common;

public final class Protocol {

    public static final int DEFAULT_PORT = 8080;

    public static final String WS_PATH = "/ws";

    public static final int MAX_MESSAGE_LENGTH = 4096;

    private Protocol() {
    }

    public static String httpUrl(String host, int port) {
        return "http://" + host + ":" + port;
    }

    public static String wsUrl(String host, int port) {
        return "ws://" + host + ":" + port + WS_PATH;
    }
}

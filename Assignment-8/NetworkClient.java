package networkassignment.pkg8;

import java.io.*;
import java.net.*;
import java.util.function.Consumer;

public class NetworkClient {

    private volatile Socket socket;
    private PrintWriter out;

    public void connect(String host, int port, String username,
                        Consumer<String> listener) throws IOException {

        Socket connection = new Socket();

        socket = connection;

        try {
            connection.connect(
                    new InetSocketAddress(host, port), 5000);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));

            out = new PrintWriter(
                    connection.getOutputStream(), true);

            send("LOGIN " + username);

            Thread receiver = new Thread(() -> {

                try {
                    String message;

                    while ((message = in.readLine()) != null) {

                        listener.accept(message);

                        if (message.equals("BYE")) {
                            break;
                        }
                    }

                } catch (IOException e) {

                    if (!connection.isClosed()) {
                        listener.accept("ERR CONNECTION_LOST");
                    }

                } finally {

                    try {
                        connection.close();
                    } catch (IOException ignored) {
                    }

                    listener.accept("DISCONNECTED");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

        } catch (IOException e) {

            close();
            throw e;
        }
    }

    public synchronized void send(String command) {

        if (out != null && socket != null && !socket.isClosed()) {
            out.println(command);
        }
    }

    public void sendMessage(String message) {
        send("MSG " + message);
    }

    public void requestUsers() {
        send("USERS");
    }

    public void ping() {
        send("PING");
    }

    public void disconnect() {
        send("QUIT");
    }

    public void close() {

        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException ignored) {
        }
    }
}
    
}

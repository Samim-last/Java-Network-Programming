package networkassignment.pkg7;

import java.io.IOException;
import java.net.*;
import java.util.concurrent.*;

public class ChatServer {

    private static final int PORT = 5000;

    static final ConcurrentHashMap<String, ClientHandler> clients =
            new ConcurrentHashMap<>();

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(10);

        System.out.println("===== TCP CHAT SERVER =====");

        try (ServerSocket server = new ServerSocket()) {

            server.bind(new InetSocketAddress("127.0.0.1", PORT));

            System.out.println("Server started on port " + PORT);
            System.out.println("Waiting for clients...");

            while (true) {

                Socket socket = server.accept();

                pool.submit(new ClientHandler(socket));
            }

        } catch (IOException e) {

            System.out.println("Server error: " + e.getMessage());

        } finally {

            pool.shutdownNow();
        }
    }

    // Broadcast messages to connected clients
    public static void broadcast(String message) {

        System.out.println(message);

        for (ClientHandler client : clients.values()) {

            client.sendMessage(message);
        }
    }

    // Return connected usernames
    public static String getUsers() {

        return String.join(", ", clients.keySet());
    }
}
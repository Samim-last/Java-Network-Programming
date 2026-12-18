package networkassignment.pkg8;

import java.io.*;
import java.net.*;
import java.util.Set;
import java.util.concurrent.*;

public class ChatServer {

    private static final int PORT = 5001;

    public static void main(String[] args) {

        ChatService service = new ChatService();
        ExecutorService pool = Executors.newFixedThreadPool(20);

        Set<Socket> connections =
                ConcurrentHashMap.newKeySet();

        try (ServerSocket server = new ServerSocket()) {

            server.bind(new InetSocketAddress("127.0.0.1", PORT));

            Runnable shutdown = () -> {
                try {
                    server.close();
                } catch (IOException ignored) {
                }

                pool.shutdown();

                for (Socket socket : connections) {
                    try {
                        socket.close();
                    } catch (IOException ignored) {
                    }
                }

                try {
                    if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
                        pool.shutdownNow();
                    }
                } catch (InterruptedException e) {
                    pool.shutdownNow();
                    Thread.currentThread().interrupt();
                }

                System.out.println("Server stopped.");
            };

            Runtime.getRuntime().addShutdownHook(
                    new Thread(shutdown));

            System.out.println("===== TCP CHAT SERVER =====");
            System.out.println("Server running on port " + PORT);
            System.out.println("Waiting for clients...");
            System.out.println("Enter STOP to shut down.");

            Thread console = new Thread(() -> {
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(System.in));

                try {
                    String command;

                    while ((command = input.readLine()) != null) {
                        if (command.equalsIgnoreCase("STOP")) {
                            server.close();
                            break;
                        }
                    }
                } catch (IOException ignored) {
                }
            });

            console.setDaemon(true);
            console.start();

            try {
                while (!server.isClosed()) {

                    Socket socket = server.accept();
                    connections.add(socket);

                    pool.submit(() -> {
                        try {
                            new ClientHandler(socket, service).run();
                        } finally {
                            connections.remove(socket);
                        }
                    });
                }
            } catch (SocketException e) {
                if (!server.isClosed()) {
                    throw e;
                }
            } finally {
                shutdown.run();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        } finally {
            pool.shutdownNow();
        }
    }
}
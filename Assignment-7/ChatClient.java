package networkassignment.pkg7;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        String host = "127.0.0.1";
        int port = 5000;

        try (Socket socket = new Socket();
             Scanner scanner = new Scanner(System.in)) {

            socket.connect(new InetSocketAddress(host, port), 5000);

            try (BufferedReader in = new BufferedReader(
                         new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(
                         socket.getOutputStream(), true)) {

                System.out.println("===== TCP CHAT CLIENT =====");
                System.out.println("Connected to server.");

                System.out.println("\nAvailable commands:");
                System.out.println("JOIN username");
                System.out.println("MSG message");
                System.out.println("USERS");
                System.out.println("QUIT");
                System.out.println("--------------------------");

                // Background thread for receiving messages
                Thread receiver = new Thread(() -> {

                    try {

                        String message;

                        while ((message = in.readLine()) != null) {

                            System.out.println(message);
                        }

                    } catch (IOException e) {

                        if (!socket.isClosed()) {

                            System.out.println("Connection lost.");
                        }
                    }
                });

                receiver.setDaemon(true);
                receiver.start();

                // Send commands to server
                while (scanner.hasNextLine()) {

                    String command = scanner.nextLine().trim();

                    out.println(command);

                    if (command.equals("QUIT")) {

                        receiver.join(3000);
                        break;
                    }
                }
            }

        } catch (ConnectException e) {

            System.out.println("Error: Server is not running.");

        } catch (SocketTimeoutException e) {

            System.out.println("Error: Connection timed out.");

        } catch (IOException e) {

            System.out.println("Network error: " + e.getMessage());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}
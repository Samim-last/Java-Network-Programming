package networkassignment.pkg7;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private String username;
    private PrintWriter out;

    public ClientHandler(Socket socket) {

        this.socket = socket;
    }

    @Override
    public void run() {

        try (Socket client = socket;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(client.getInputStream()));
             PrintWriter writer = new PrintWriter(
                     client.getOutputStream(), true)) {

            out = writer;

            sendMessage("Welcome! Enter JOIN username");

            String command;

            while ((command = in.readLine()) != null) {

                command = command.trim();

                // JOIN command
                if (command.startsWith("JOIN ")) {

                    if (username != null) {

                        sendMessage("Error: You have already joined.");
                        continue;
                    }

                    String name = command.substring(5).trim();

                    if (!name.matches("[a-zA-Z0-9_]{1,20}")) {

                        sendMessage("Error: Invalid username.");
                        continue;
                    }

                    if (ChatServer.clients.putIfAbsent(name, this) != null) {

                        sendMessage("Error: Username already taken.");
                        continue;
                    }

                    username = name;

                    ChatServer.broadcast(username + " joined the chat.");

                } else if (command.equals("QUIT")) {

                    sendMessage("BYE");
                    break;

                } else if (username == null) {

                    sendMessage("Error: Join the chat first.");

                // MSG command
                } else if (command.startsWith("MSG ")) {

                    String message = command.substring(4).trim();

                    if (!message.isEmpty()) {

                        ChatServer.broadcast(username + ": " + message);

                    } else {

                        sendMessage("Error: Message cannot be empty.");
                    }

                // USERS command
                } else if (command.equals("USERS")) {

                    sendMessage("Online users: " + ChatServer.getUsers());

                } else {

                    sendMessage("Error: Unknown command.");
                }
            }

        } catch (IOException e) {

            System.out.println("Client error: " + e.getMessage());

        } finally {

            if (username != null) {

                ChatServer.clients.remove(username, this);

                ChatServer.broadcast(username + " left the chat.");
            }
        }
    }

    public synchronized void sendMessage(String message) {

        if (out != null) {

            out.println(message);
        }
    }
}
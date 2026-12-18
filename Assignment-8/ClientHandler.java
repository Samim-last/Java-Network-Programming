package networkassignment.pkg8;

import java.io.*;
import java.net.Socket;
import java.util.Locale;

public class ClientHandler implements Runnable {

    private final Socket socket;
    private final ChatService service;

    private String username;
    private PrintWriter out;

    public ClientHandler(Socket socket, ChatService service) {

        this.socket = socket;
        this.service = service;
    }

    @Override
    public void run() {

        try (Socket client = socket;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(client.getInputStream()));
             PrintWriter writer = new PrintWriter(
                     client.getOutputStream(), true)) {

            out = writer;

            System.out.println("Connected: "
                    + client.getRemoteSocketAddress());

            String request;

            while ((request = in.readLine()) != null) {

                String[] parts = request.trim().split("\\s+", 2);

                String command = parts[0].toUpperCase(Locale.ROOT);

                String data = parts.length > 1
                        ? parts[1].trim() : "";

                if (command.equals("QUIT")) {

                    send("BYE");
                    break;
                }

                if (command.equals("LOGIN")) {

                    if (username != null) {

                        send("ERR ALREADY_LOGGED_IN");

                    } else if (!data.matches("[a-zA-Z0-9_]{1,20}")) {

                        send("ERR INVALID_USERNAME");

                    } else if (!service.login(data, this)) {

                        send("ERR USERNAME_IN_USE");

                    } else {

                        username = data;

                        send("OK LOGIN");
                        service.broadcast("JOINED " + username);
                    }

                    continue;
                }

                if (username == null) {

                    send("ERR NOT_AUTHENTICATED");
                    continue;
                }

                switch (command) {

                    case "MSG":

                        if (data.isEmpty()) {

                            send("ERR EMPTY_MESSAGE");

                        } else if (data.length() > 1000) {

                            send("ERR MESSAGE_TOO_LONG");

                        } else {

                            send("OK MESSAGE");

                            service.broadcast(
                                    "MESSAGE " + username + ": " + data);
                        }

                        break;

                    case "USERS":

                        send("USERS " + service.getUsers());
                        break;

                    case "PING":

                        send("PONG");
                        break;

                    default:

                        send("ERR UNKNOWN_COMMAND");
                }
            }

        } catch (IOException e) {

            System.out.println("Client disconnected: "
                    + e.getMessage());

        } finally {

            if (username != null) {
                service.logout(username, this);
            }
        }
    }

    public synchronized void send(String message) {

        if (out != null) {
            out.println(message);
        }
    }
}
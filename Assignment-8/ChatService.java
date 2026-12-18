package networkassignment.pkg8;

import java.util.concurrent.ConcurrentHashMap;

public class ChatService {

    private final ConcurrentHashMap<String, ClientHandler> clients =
            new ConcurrentHashMap<>();

    public boolean login(String username, ClientHandler client) {

        return clients.putIfAbsent(username, client) == null;
    }

    public void logout(String username, ClientHandler client) {

        if (clients.remove(username, client)) {
            broadcast("LEFT " + username);
        }
    }

    public void broadcast(String message) {

        System.out.println(message);

        for (ClientHandler client : clients.values()) {
            client.send(message);
        }
    }

    public String getUsers() {

        return String.join(", ", clients.keySet());
    }
}
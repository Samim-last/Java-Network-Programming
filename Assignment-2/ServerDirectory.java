package networkassignment.pkg2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class ServerDirectory {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create an ArrayList of servers
        ArrayList<Server> servers = new ArrayList<>();

        servers.add(new Server("WebServer", "example.com", 80, "HTTP"));
        servers.add(new Server("SecureServer", "google.com", 443, "HTTPS"));
        servers.add(new Server("FileServer", "ftp.example.com", 21, "FTP"));
        servers.add(new Server("MailServer", "mail.example.com", 25, "SMTP"));
        servers.add(new Server("LocalServer", "localhost", 8080, "HTTP"));

        // Create a HashMap
        HashMap<String, Server> serverMap = new HashMap<>();

        for (Server server : servers) {
            serverMap.put(server.getName().toLowerCase(), server);
        }

        // Display all servers
        System.out.println("===== SERVER DIRECTORY =====");

        for (Server server : servers) {
            server.displayInfo();
        }

        // Search by protocol
        System.out.print("\nEnter protocol to search: ");
        String protocol = input.nextLine().trim();

        boolean found = false;

        for (Server server : servers) {
            if (server.getProtocol().equalsIgnoreCase(protocol)) {
                server.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No servers found with this protocol.");
        }

        // Search by server name
        System.out.print("\nEnter server name to search: ");
        String name = input.nextLine().trim();

        Server result = serverMap.get(name.toLowerCase());

        if (result != null) {
            result.displayInfo();
        } else {
            System.out.println("Server not found.");
        }

        input.close();
    }
}
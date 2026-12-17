package networkassignment.pkg2;

public class Server {

    private String name;
    private String host;
    private int port;
    private String protocol;

    // Constructor
    public Server(String name, String host, int port, String protocol) {

        if (port < 0 || port > 65535) {
            throw new IllegalArgumentException("Invalid port number.");
        }

        this.name = name;
        this.host = host;
        this.port = port;
        this.protocol = protocol;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

    public String getProtocol() {
        return protocol;
    }

    // Display server information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Host: " + host);
        System.out.println("Port: " + port);
        System.out.println("Protocol: " + protocol);
        System.out.println("------------------------");
    }
}
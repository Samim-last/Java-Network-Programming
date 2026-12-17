package networkassignment.pkg5;

import java.net.*;
import java.io.IOException;
import java.util.Scanner;

public class ConnectionTester {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            System.out.println("===== NETWORK CONNECTION TESTER =====");

            System.out.print("Enter hostname: ");
            String host = input.nextLine().trim();

            System.out.print("Enter port: ");
            int port = Integer.parseInt(input.nextLine().trim());

            System.out.print("Enter timeout (milliseconds): ");
            int timeout = Integer.parseInt(input.nextLine().trim());

            // Input validation
            if (host.isEmpty()) {
                throw new IllegalArgumentException("Hostname cannot be empty.");
            }

            if (port < 1 || port > 65535) {
                throw new IllegalArgumentException("Port must be between 1 and 65535.");
            }

            if (timeout <= 0) {
                throw new IllegalArgumentException("Timeout must be greater than zero.");
            }

            // Hostname resolution
            InetAddress address = InetAddress.getByName(host);

            System.out.println("\nResolved IP: " + address.getHostAddress());
            System.out.println("Attempting connection...");

            // TCP connection with automatic resource cleanup
            try (Socket socket = new Socket()) {

                socket.connect(new InetSocketAddress(address, port), timeout);

                System.out.println("Connection successful!");
                System.out.println("Host: " + host);
                System.out.println("Port: " + port);
            }

        } catch (NumberFormatException e) {

            reportError("Port and timeout must be numeric.", e);

        } catch (IllegalArgumentException e) {

            reportError(e.getMessage(), e);

        } catch (UnknownHostException e) {

            reportError("Unable to resolve hostname.", e);

        } catch (ConnectException e) {

            reportError("Unable to connect to the server.", e);

        } catch (SocketTimeoutException e) {

            reportError("Connection timed out.", e);

        } catch (IOException e) {

            reportError("A network I/O error occurred.", e);

        } finally {

            System.out.println("\nConnection test completed.");
        }
    }

    // User-friendly messages and developer diagnostics
    private static void reportError(String message, Exception e) {

        System.out.println("\nError: " + message);

        System.out.println("\n--- Developer Diagnostics ---");
        System.out.println("Exception: " + e.getClass().getSimpleName());
        System.out.println("Details: " + e.getMessage());
    }
}
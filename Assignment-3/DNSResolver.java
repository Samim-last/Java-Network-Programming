package networkassignment.pkg3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class DNSResolver {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== DNS RESOLVER =====");
        System.out.print("Enter a hostname: ");

        String hostname = input.nextLine().trim();

        try {
            InetAddress[] addresses = InetAddress.getAllByName(hostname);

            System.out.println("\nHostname: " + hostname);
            System.out.println("Total IP Addresses: " + addresses.length);

            for (InetAddress address : addresses) {
                System.out.println("IP Address: " + address.getHostAddress());
            }

        } catch (UnknownHostException e) {
            System.out.println("Error: Unable to resolve hostname.");
        }

        input.close();
    }
}
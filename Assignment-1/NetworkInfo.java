package networkassignment.pkg1;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class NetworkInfo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            InetAddress local = InetAddress.getLocalHost();

            System.out.println("Local Host Name: " + local.getHostName());
            System.out.println("Local IP Address: " + local.getHostAddress());

            System.out.print("Enter a hostname: ");
            String hostname = input.nextLine();

            InetAddress address = InetAddress.getByName(hostname);

            System.out.println("IP Address: " + address.getHostAddress());

        } catch (UnknownHostException e) {
            System.out.println("Error: Unable to resolve hostname.");
        }

        input.close();
    }
}
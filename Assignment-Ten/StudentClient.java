package networkassignment.pkg10;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class StudentClient {

    public static void main(String[] args) {

        try (Socket socket = new Socket("127.0.0.1", 5003);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(
                     socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to Student Server.");

            while (true) {

                System.out.println("\n===== STUDENT MANAGEMENT =====");
                System.out.println("1. Add Student");
                System.out.println("2. Find Student");
                System.out.println("3. List Students");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");
                System.out.print("Select an option: ");

                String choice = scanner.nextLine();

                String request;
                String id, name, email, department;

                switch (choice) {

                    case "1":

                        System.out.print("Name: ");
                        name = scanner.nextLine();

                        System.out.print("Email: ");
                        email = scanner.nextLine();

                        System.out.print("Department: ");
                        department = scanner.nextLine();

                        request = "ADD|" + name + "|"
                                + email + "|" + department;

                        break;

                    case "2":

                        System.out.print("Student ID: ");
                        id = scanner.nextLine();

                        request = "FIND|" + id;

                        break;

                    case "3":

                        request = "LIST";

                        break;

                    case "4":

                        System.out.print("Student ID: ");
                        id = scanner.nextLine();

                        System.out.print("New name: ");
                        name = scanner.nextLine();

                        System.out.print("New email: ");
                        email = scanner.nextLine();

                        System.out.print("New department: ");
                        department = scanner.nextLine();

                        request = "UPDATE|" + id + "|" + name
                                + "|" + email + "|" + department;

                        break;

                    case "5":

                        System.out.print("Student ID: ");
                        id = scanner.nextLine();

                        request = "DELETE|" + id;

                        break;

                    case "6":

                        request = "QUIT";

                        break;

                    default:

                        System.out.println("Invalid option.");
                        continue;
                }

                out.println(request);

                String response;

                while ((response = in.readLine()) != null
                        && !response.equals("END")) {

                    System.out.println(response);
                }

                if (response == null || choice.equals("6")) {

                    break;
                }
            }

        } catch (ConnectException e) {

            System.out.println("Error: Start the server first.");

        } catch (IOException e) {

            System.out.println("Connection error: " + e.getMessage());
        }
    }
}
package networkassignment.pkg10;

import java.io.*;
import java.net.*;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.*;

public class StudentServer {

    private static final int PORT = 5003;
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {

        ExecutorService pool = Executors.newFixedThreadPool(5);

        try {

            DatabaseConnection.initialize();

            try (ServerSocket server = new ServerSocket()) {

                server.bind(new InetSocketAddress(
                        "127.0.0.1", PORT));

                System.out.println("===== STUDENT SERVER =====");
                System.out.println("Server running on port " + PORT);
                System.out.println("Waiting for clients...");

                while (true) {

                    Socket socket = server.accept();

                    pool.execute(() -> handleClient(socket));
                }
            }

        } catch (IOException | SQLException e) {

            System.out.println("Server error: " + e.getMessage());

        } finally {

            pool.shutdown();
        }
    }

    private static void handleClient(Socket socket) {

        try (Socket client = socket;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(client.getInputStream()));
             PrintWriter out = new PrintWriter(
                     client.getOutputStream(), true)) {

            System.out.println("Client connected.");

            String request;

            while ((request = in.readLine()) != null) {

                System.out.println("Request: " + request);

                if (request.equalsIgnoreCase("QUIT")) {

                    out.println("Disconnected successfully.");
                    out.println("END");
                    break;
                }

                out.println(processRequest(request));
                out.println("END");
            }

        } catch (IOException e) {

            System.out.println("Client connection error.");

        } finally {

            System.out.println("Client disconnected.");
        }
    }

    private static String processRequest(String request) {

        String[] parts = request.split("\\|", -1);

        try {

            switch (parts[0].toUpperCase()) {

                case "ADD":

                    if (parts.length != 4
                            || !validStudent(parts[1], parts[2], parts[3])) {

                        return "ERROR: Invalid student information.";
                    }

                    return dao.add(new Student(
                            0, parts[1], parts[2], parts[3]))
                            ? "SUCCESS: Student added."
                            : "ERROR: Student not added.";

                case "FIND":

                    if (parts.length != 2) {

                        return "ERROR: Invalid command.";
                    }

                    Student student = dao.find(parseId(parts[1]));

                    return student != null
                            ? "SUCCESS: " + student
                            : "ERROR: Student not found.";

                case "LIST":

                    if (parts.length != 1) {

                        return "ERROR: Invalid command.";
                    }

                    List<Student> students = dao.findAll();

                    if (students.isEmpty()) {

                        return "No students found.";
                    }

                    StringBuilder result = new StringBuilder();

                    result.append("ID | Name | Email | Department");

                    for (Student s : students) {

                        result.append("\n").append(s);
                    }

                    return result.toString();

                case "UPDATE":

                    if (parts.length != 5
                            || !validStudent(parts[2], parts[3], parts[4])) {

                        return "ERROR: Invalid student information.";
                    }

                    return dao.update(new Student(
                            parseId(parts[1]), parts[2],
                            parts[3], parts[4]))
                            ? "SUCCESS: Student updated."
                            : "ERROR: Student not found.";

                case "DELETE":

                    if (parts.length != 2) {

                        return "ERROR: Invalid command.";
                    }

                    return dao.delete(parseId(parts[1]))
                            ? "SUCCESS: Student deleted."
                            : "ERROR: Student not found.";

                default:

                    return "ERROR: Unknown command.";
            }

        } catch (IllegalArgumentException e) {

            return "ERROR: Invalid student ID.";

        } catch (SQLException e) {

            if (e.getErrorCode() == 19) {

                return "ERROR: Duplicate email or constraint violation.";
            }

            System.out.println("Database error: " + e.getMessage());

            return "ERROR: Database operation failed.";
        }
    }

    private static int parseId(String value) {

        int id = Integer.parseInt(value);

        if (id <= 0) {

            throw new IllegalArgumentException("Invalid ID");
        }

        return id;
    }

    private static boolean validStudent(
            String name, String email, String department) {

        return !name.trim().isEmpty()
                && name.length() <= 100
                && email.length() <= 150
                && email.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")
                && !department.trim().isEmpty()
                && department.length() <= 100;
    }
}
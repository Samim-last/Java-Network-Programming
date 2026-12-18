package networkassignment.pkg9;

import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.Scanner;

public class FileTransferClient {

    private static final String HOST = "127.0.0.1";
    private static final int PORT = 5002;
    private static final int BUFFER_SIZE = 8192;
    private static final long MAX_SIZE = 50L * 1024 * 1024;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== FILE TRANSFER CLIENT =====");
        System.out.print("Enter file path: ");

        String filePath = scanner.nextLine().trim();

        // Remove quotation marks from copied Windows paths
        if (filePath.startsWith("\"") && filePath.endsWith("\"")
                && filePath.length() >= 2) {

            filePath = filePath.substring(1, filePath.length() - 1);
        }

        try {

            Path file = Paths.get(filePath);

            if (!Files.isRegularFile(file)
                    || !Files.isReadable(file)) {

                System.out.println("Error: File not found or unreadable.");
                return;
            }

            long fileSize = Files.size(file);

            if (fileSize > MAX_SIZE) {

                System.out.println("Error: Maximum file size is 50 MB.");
                return;
            }

            try (Socket socket = new Socket()) {

                socket.connect(
                        new InetSocketAddress(HOST, PORT), 5000);

                socket.setSoTimeout(30000);

                try (DataOutputStream out = new DataOutputStream(
                             new BufferedOutputStream(
                                     socket.getOutputStream()));

                     DataInputStream in = new DataInputStream(
                             new BufferedInputStream(
                                     socket.getInputStream()));

                     BufferedInputStream fileIn =
                             new BufferedInputStream(
                                     Files.newInputStream(file))) {

                    System.out.println("Connected to server.");

                    String filename = file.getFileName().toString();

                    System.out.println("Filename: " + filename);
                    System.out.println("File size: " + fileSize + " bytes");

                    // Send file metadata
                    out.writeUTF(filename);
                    out.writeLong(fileSize);
                    out.flush();

                    String response = in.readUTF();

                    if (!response.equals("READY")) {

                        System.out.println(response);
                        return;
                    }

                    byte[] buffer = new byte[BUFFER_SIZE];

                    long sent = 0;

                    while (sent < fileSize) {

                        int bytesRead = fileIn.read(
                                buffer, 0,
                                (int) Math.min(buffer.length,
                                        fileSize - sent));

                        if (bytesRead == -1) {

                            throw new EOFException(
                                    "Source file ended unexpectedly.");
                        }

                        out.write(buffer, 0, bytesRead);

                        sent += bytesRead;

                        System.out.printf(
                                "\rSent: %d / %d bytes (%.1f%%)",
                                sent, fileSize,
                                sent * 100.0 / fileSize);
                    }

                    out.flush();

                    System.out.println("\nTotal sent: "
                            + sent + " bytes");

                    System.out.println(in.readUTF());
                }
            }

        } catch (ConnectException e) {

            System.out.println("Error: Server is not running.");

        } catch (SocketTimeoutException e) {

            System.out.println("Error: Connection or transfer timed out.");

        } catch (EOFException e) {

            System.out.println("Error: Unexpected end of stream.");

        } catch (InvalidPathException e) {

            System.out.println("Error: Invalid file path.");

        } catch (IOException e) {

            System.out.println("I/O Error: " + e.getMessage());
        }
    }
}
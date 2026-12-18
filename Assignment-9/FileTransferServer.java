package networkassignment.pkg9;

import java.io.*;
import java.net.*;
import java.nio.file.*;

public class FileTransferServer {

    private static final int PORT = 5002;
    private static final int BUFFER_SIZE = 8192;
    private static final long MAX_SIZE = 50L * 1024 * 1024;

    public static void main(String[] args) {

        Path folder = Paths.get("received_files")
                .toAbsolutePath().normalize();

        try (ServerSocket server = new ServerSocket()) {

            Files.createDirectories(folder);

            server.bind(new InetSocketAddress("127.0.0.1", PORT));

            System.out.println("===== FILE TRANSFER SERVER =====");
            System.out.println("Server running on port " + PORT);
            System.out.println("Destination: " + folder);
            System.out.println("Waiting for clients...");

            while (true) {

                try (Socket socket = server.accept()) {

                    socket.setSoTimeout(30000);

                    receiveFile(socket, folder);

                } catch (IOException e) {

                    System.out.println("Transfer error: "
                            + e.getMessage());
                }

                System.out.println("\nWaiting for next client...");
            }

        } catch (IOException e) {

            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void receiveFile(Socket socket, Path folder)
            throws IOException {

        Path temporaryFile = null;

        try (DataInputStream in = new DataInputStream(
                     new BufferedInputStream(socket.getInputStream()));

             DataOutputStream out = new DataOutputStream(
                     new BufferedOutputStream(socket.getOutputStream()))) {

            String filename = in.readUTF();
            long fileSize = in.readLong();

            System.out.println("\nClient connected.");
            System.out.println("Filename: " + filename);
            System.out.println("File size: " + fileSize + " bytes");

            // Validate filename
            if (!filename.matches("[a-zA-Z0-9_ .-]{1,200}")
                    || filename.equals(".")
                    || filename.equals("..")
                    || filename.endsWith(".")
                    || filename.endsWith(" ")) {

                out.writeUTF("ERROR: Invalid filename.");
                out.flush();
                return;
            }

            // Validate file size
            if (fileSize < 0 || fileSize > MAX_SIZE) {

                out.writeUTF("ERROR: Invalid or oversized file.");
                out.flush();
                return;
            }

            Path destination = folder.resolve(filename).normalize();

            if (!destination.getParent().equals(folder)
                    || Files.exists(destination)) {

                out.writeUTF("ERROR: Invalid destination or file exists.");
                out.flush();
                return;
            }

            temporaryFile = Files.createTempFile(
                    folder, "transfer-", ".part");

            out.writeUTF("READY");
            out.flush();

            byte[] buffer = new byte[BUFFER_SIZE];

            long received = 0;

            try (BufferedOutputStream fileOut =
                         new BufferedOutputStream(
                                 Files.newOutputStream(temporaryFile))) {

                while (received < fileSize) {

                    int bytesRead = in.read(
                            buffer, 0,
                            (int) Math.min(buffer.length,
                                    fileSize - received));

                    if (bytesRead == -1) {

                        throw new EOFException(
                                "Transfer interrupted.");
                    }

                    fileOut.write(buffer, 0, bytesRead);

                    received += bytesRead;

                    System.out.printf(
                            "\rReceived: %d / %d bytes (%.1f%%)",
                            received, fileSize,
                            received * 100.0 / fileSize);
                }
            }

            Files.move(temporaryFile, destination);
            temporaryFile = null;

            System.out.println("\nFile received successfully!");
            System.out.println("Total received: " + received + " bytes");
            System.out.println("Saved to: " + destination);

            out.writeUTF("SUCCESS: File received successfully.");
            out.flush();

        } finally {

            if (temporaryFile != null) {

                Files.deleteIfExists(temporaryFile);
            }
        }
    }
}
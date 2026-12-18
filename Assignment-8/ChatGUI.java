package networkassignment.pkg8;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.*;

public class ChatGUI extends JFrame {

    private final JTextField hostField =
            new JTextField("127.0.0.1");

    private final JTextField portField =
            new JTextField("5001");

    private final JTextField usernameField =
            new JTextField();

    private final JTextField messageField =
            new JTextField();

    private final JTextArea messageArea =
            new JTextArea();

    private final JButton connectButton =
            new JButton("Connect");

    private final JButton disconnectButton =
            new JButton("Disconnect");

    private final JButton sendButton =
            new JButton("Send");

    private final JButton usersButton =
            new JButton("Users");

    private final JButton pingButton =
            new JButton("Ping");

    private final JLabel statusLabel =
            new JLabel("Status: Disconnected");

    private final ExecutorService networkWorker =
            Executors.newSingleThreadExecutor();

    private NetworkClient client;

    public ChatGUI() {

        setTitle("Network Programming - Assignment 08");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel connectionPanel = new JPanel(
                new GridLayout(4, 2, 8, 8));

        connectionPanel.add(new JLabel("Server Host:"));
        connectionPanel.add(hostField);

        connectionPanel.add(new JLabel("Port:"));
        connectionPanel.add(portField);

        connectionPanel.add(new JLabel("Username:"));
        connectionPanel.add(usernameField);

        connectionPanel.add(connectButton);
        connectionPanel.add(disconnectButton);

        messageArea.setEditable(false);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(messageArea);

        JPanel messagePanel = new JPanel(new BorderLayout(8, 8));

        messagePanel.add(messageField, BorderLayout.CENTER);
        messagePanel.add(sendButton, BorderLayout.EAST);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));

        controls.add(usersButton);
        controls.add(pingButton);
        controls.add(statusLabel);

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        bottomPanel.add(messagePanel, BorderLayout.NORTH);
        bottomPanel.add(controls, BorderLayout.SOUTH);

        mainPanel.add(connectionPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setConnected(false);

        connectButton.addActionListener(e -> connect());

        disconnectButton.addActionListener(e -> {

            NetworkClient current = client;

            disconnectButton.setEnabled(false);

            if (current != null) {
                networkWorker.execute(current::disconnect);
            }
        });

        sendButton.addActionListener(e -> sendMessage());

        messageField.addActionListener(e -> sendMessage());

        usersButton.addActionListener(e -> {

            NetworkClient current = client;

            if (current != null) {
                networkWorker.execute(current::requestUsers);
            }
        });

        pingButton.addActionListener(e -> {

            NetworkClient current = client;

            if (current != null) {
                networkWorker.execute(current::ping);
            }
        });

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                if (client != null) {
                    client.close();
                }

                networkWorker.shutdownNow();
                dispose();
            }
        });
    }

    private void connect() {

        String host = hostField.getText().trim();
        String username = usernameField.getText().trim();

        int port;

        try {

            port = Integer.parseInt(portField.getText().trim());

            if (port < 1 || port > 65535) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            showMessage("Error: Invalid port.");
            return;
        }

        if (host.isEmpty() || username.isEmpty()) {

            showMessage("Error: Enter host and username.");
            return;
        }

        connectButton.setEnabled(false);
        statusLabel.setText("Status: Connecting...");

        NetworkClient connection = new NetworkClient();

        client = connection;

        networkWorker.execute(() -> {

            try {

                connection.connect(host, port, username,
                        message -> SwingUtilities.invokeLater(() -> {

                            if (client == connection) {
                                handleMessage(message);
                            }
                        }));

            } catch (Exception e) {

                SwingUtilities.invokeLater(() -> {

                    if (client == connection) {

                        showMessage("Connection failed: "
                                + e.getMessage());

                        setConnected(false);
                    }
                });
            }
        });
    }

    private void handleMessage(String message) {

        showMessage(message);

        if (message.equals("OK LOGIN")) {

            setConnected(true);

        } else if (message.equals("DISCONNECTED")
                || message.equals("BYE")) {

            setConnected(false);

        } else if (message.equals("ERR USERNAME_IN_USE")
                || message.equals("ERR INVALID_USERNAME")) {

            if (client != null) {
                client.close();
            }

            setConnected(false);
        }
    }

    private void sendMessage() {

        String message = messageField.getText().trim();

        NetworkClient current = client;

        if (!message.isEmpty() && current != null) {

            networkWorker.execute(
                    () -> current.sendMessage(message));

            messageField.setText("");
        }
    }

    private void showMessage(String message) {

        messageArea.append(message + "\n");

        messageArea.setCaretPosition(
                messageArea.getDocument().getLength());
    }

    private void setConnected(boolean connected) {

        connectButton.setEnabled(!connected);
        disconnectButton.setEnabled(connected);

        sendButton.setEnabled(connected);
        usersButton.setEnabled(connected);
        pingButton.setEnabled(connected);

        hostField.setEnabled(!connected);
        portField.setEnabled(!connected);
        usernameField.setEnabled(!connected);
        messageField.setEnabled(connected);

        statusLabel.setText(connected
                ? "Status: Connected"
                : "Status: Disconnected");

        statusLabel.setForeground(connected
                ? new Color(0, 128, 0)
                : Color.RED);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new ChatGUI().setVisible(true);
        });
    }
}
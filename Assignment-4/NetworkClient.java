package networkassignment.pkg4;

import javax.swing.*;
import java.awt.*;

public class NetworkClient extends JFrame {

    private JTextField hostField, portField, messageField;
    private JComboBox<String> protocolBox;
    private JTextArea logArea;
    private JButton connectButton, disconnectButton, sendButton, clearButton;
    private JLabel statusLabel;

    public NetworkClient() {

        setTitle("Network Client");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Connection panel
        JPanel connectionPanel = new JPanel(new FlowLayout());

        hostField = new JTextField("localhost", 12);
        portField = new JTextField("5000", 5);
        protocolBox = new JComboBox<>(new String[]{"TCP", "UDP"});

        connectButton = new JButton("Connect");
        disconnectButton = new JButton("Disconnect");

        connectionPanel.add(new JLabel("Host:"));
        connectionPanel.add(hostField);
        connectionPanel.add(new JLabel("Port:"));
        connectionPanel.add(portField);
        connectionPanel.add(protocolBox);
        connectionPanel.add(connectButton);
        connectionPanel.add(disconnectButton);

        add(connectionPanel, BorderLayout.NORTH);

        // Message and log area
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);

        add(new JScrollPane(logArea), BorderLayout.CENTER);

        // Message panel
        JPanel messagePanel = new JPanel(new BorderLayout(5, 5));

        messageField = new JTextField();
        sendButton = new JButton("Send");
        clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        messagePanel.add(messageField, BorderLayout.CENTER);
        messagePanel.add(buttonPanel, BorderLayout.EAST);

        // Status panel
        statusLabel = new JLabel("Status: Disconnected");
        statusLabel.setForeground(Color.RED);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(messagePanel, BorderLayout.NORTH);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        disconnectButton.setEnabled(false);
        sendButton.setEnabled(false);

        // Button events
        connectButton.addActionListener(e -> connect());
        disconnectButton.addActionListener(e -> disconnect());
        sendButton.addActionListener(e -> sendMessage());
        clearButton.addActionListener(e -> logArea.setText(""));

        logArea.append("Network Client initialized.\n");
    }

    private void connect() {

        String host = hostField.getText().trim();
        String protocol = protocolBox.getSelectedItem().toString();

        try {

            int port = Integer.parseInt(portField.getText().trim());

            if (host.isEmpty() || port < 0 || port > 65535) {
                JOptionPane.showMessageDialog(this,
                        "Invalid host or port.");
                return;
            }

            logArea.append("Connected to " + host + ":" 
                    + port + " using " + protocol + " (Simulated)\n");

            statusLabel.setText("Status: Connected");
            statusLabel.setForeground(new Color(0, 128, 0));

            connectButton.setEnabled(false);
            disconnectButton.setEnabled(true);
            sendButton.setEnabled(true);

            hostField.setEnabled(false);
            portField.setEnabled(false);
            protocolBox.setEnabled(false);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Port must be a valid number.");
        }
    }

    private void disconnect() {

        logArea.append("Disconnected from server.\n");

        statusLabel.setText("Status: Disconnected");
        statusLabel.setForeground(Color.RED);

        connectButton.setEnabled(true);
        disconnectButton.setEnabled(false);
        sendButton.setEnabled(false);

        hostField.setEnabled(true);
        portField.setEnabled(true);
        protocolBox.setEnabled(true);
    }

    private void sendMessage() {

        String message = messageField.getText().trim();

        if (!message.isEmpty()) {
            logArea.append("Sent (Simulated): " + message + "\n");
            messageField.setText("");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new NetworkClient().setVisible(true);
        });
    }
}
Network Programming – Assignment 04

Student: Ahmad Samim Hasanzada  
Lecturer: Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 04

1. Introduction

This assignment demonstrates Java GUI programming by developing a Swing-based Network Client application with event handling, input validation and simulated network communication.

2. Application Features

- Host and port input fields.
- TCP and UDP protocol selection.
- Connect, Disconnect, Send and Clear buttons.
- Scrollable message and log area.
- Host and port validation.
- Simulated connection and disconnection.
- Dynamic connection status display.

3. GUI Components

| Component | Purpose |
|---|---|
| JFrame | Main application window |
| JPanel | Organizing interface components |
| JLabel | Displaying labels and connection status |
| JTextField | Entering host, port and messages |
| JButton | Performing user actions |
| JComboBox | Selecting network protocols |
| JTextArea | Displaying messages and logs |
| JScrollPane | Providing scrollable content |
| JOptionPane | Displaying validation errors |

4. Layout Design

The application uses BorderLayout to organize the main window and FlowLayout to arrange connection controls and buttons. Nested JPanel containers organize the interface into logical sections.

5. Event Handling

ActionListener handles user interactions with the application buttons. Each button performs a specific operation, including connecting, disconnecting, sending messages and clearing logs.

SwingUtilities.invokeLater() ensures that the graphical interface is initialized on the Event Dispatch Thread.

6. Input Validation

The application validates the following conditions:

- Empty hostname.
- Non-numeric port values.
- Port numbers outside the range of 0–65535.

Invalid inputs are handled through error dialogs.

7. Program Execution

Successful connection and message simulation:

![Successful Execution](Successful-Execution.png)

Input validation and error handling:

![Error Handling](Error-Handling.png)

8. Functionality Testing

| Test | Result |
|---|---|
| Connection | Passed |
| Message sending | Passed |
| Disconnection | Passed |
| Invalid port | Passed |
| Non-numeric port | Passed |
| Empty hostname | Passed |
| Clear button | Passed |

9. Technologies Used

- Java
- Java Swing
- Java AWT
- Apache NetBeans IDE
- Event-driven programming

10. Conclusion

This assignment demonstrates Java GUI development, layout management, event-driven programming and input validation. The application provides a foundation for future socket-based network communication.

All connection and message operations are simulated without establishing an actual network connection.

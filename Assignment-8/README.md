Network Programming – Assignment 08

Student: Ahmad Samim Hasanzada  
Lecturer: Dr. Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 08

1. Introduction

This assignment demonstrates the development of a complete Java client-server chat application with a Swing graphical user interface, persistent TCP connections, concurrent client handling and structured application protocols.

2. Application Features

- Multiple simultaneous client connections.
- Graphical user interface using Java Swing.
- Unique username registration.
- Real-time message broadcasting.
- Online users list.
- Server responsiveness checking.
- Thread-safe client management.
- Background network communication.
- Graceful client and server shutdown.
- Exception handling and input validation.

3. Java Classes

| Class | Purpose |
|---|---|
| ChatServer.java | Manages server connections and thread pool |
| ClientHandler.java | Processes client sessions and protocol commands |
| ChatService.java | Manages shared users and message broadcasting |
| NetworkClient.java | Handles client-side network communication |
| ChatGUI.java | Provides the graphical user interface |

4. System Architecture

The application follows a layered client-server architecture based on separation of concerns.

```text
        CLIENT SIDE
    +------------------+
    |     ChatGUI      |
    +------------------+
             |
    +------------------+
    |  NetworkClient   |
    +------------------+
             |
       TCP Connection
             |
    +------------------+
    |    ChatServer    |
    +------------------+
             |
    +------------------+
    | Fixed Thread Pool|
    +------------------+
             |
    +------------------+
    |  ClientHandler   |
    +------------------+
             |
    +------------------+
    |   ChatService    |
    +------------------+
             |
    +------------------+
    |   User Registry  |
    +------------------+
        SERVER SIDE
```

5. Communication Protocol

The application uses a line-based request-response protocol over a persistent TCP connection.

| Command | Example | Response |
|---|---|---|
| LOGIN | LOGIN Samim | OK LOGIN |
| MSG | MSG Hello | OK MESSAGE |
| USERS | USERS | Connected usernames |
| PING | PING | PONG |
| QUIT | QUIT | BYE |

The server also broadcasts MESSAGE, JOINED and LEFT events to connected clients.

6. Network Configuration

| Parameter | Value |
|---|---|
| Transport protocol | TCP |
| Server address | 127.0.0.1 |
| Server port | 5001 |
| Worker threads | 20 |
| Connection timeout | 5000 milliseconds |
| Interface | Java Swing |

7. Multithreading and Synchronization

ExecutorService manages a fixed pool of worker threads for handling multiple client connections.

ConcurrentHashMap maintains a thread-safe registry of connected users.

A background receiver thread processes incoming messages, while SwingUtilities.invokeLater() ensures safe graphical interface updates on the Event Dispatch Thread.

8. Exception Handling and Resource Management

The application implements validation for usernames, duplicate registrations, invalid commands and connection failures.

Socket resources are closed during disconnection, and disconnected users are removed from the shared registry.

The server supports controlled shutdown through the STOP command.

9. Testing Report

| Test Scenario | Expected Result |
|---|---|
| GUI connection | Successful login |
| Multiple clients | Simultaneous connections |
| Message broadcasting | All connected users receive messages |
| Online users | Connected usernames displayed |
| PING command | PONG response |
| Duplicate username | Registration rejected |
| Client disconnection | User removed from registry |
| Server shutdown | Connections closed |

10. Program Execution

10.1. Server Execution

![Server Execution](Server-Execution.png)

10.2. GUI Connection

![GUI Connection](GUI-Connection.png)

10.3. Message Broadcasting

![Message Broadcasting](Message-Broadcasting.png)

10.4. Online Users and Ping

![Users and Ping](Users-and-Ping.png)

10.5. Graceful Shutdown

![Graceful Shutdown](Graceful-Shutdown.png)

11. Technologies Used

- Java
- Java Swing
- TCP Socket
- ServerSocket
- ExecutorService
- ConcurrentHashMap
- BufferedReader
- PrintWriter
- SwingUtilities
- Apache NetBeans IDE

12. Conclusion

This assignment demonstrates the development of a graphical multi-client TCP chat application by combining socket programming, multithreading, synchronization, protocol design and graphical user interface development.

The application follows separation of concerns to improve code organization, maintainability and extensibility.

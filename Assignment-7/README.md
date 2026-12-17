Network Programming – Assignment 07

Student: Ahmad Samim Hasanzada  
Lecturer: Dr. Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 07

1. Introduction

This assignment demonstrates socket programming in Java by developing a multi-client TCP chat system that allows multiple users to connect, communicate and exchange messages through a central server.

2. Application Features

- Multiple simultaneous client connections.
- Unique username registration.
- Real-time message broadcasting.
- Online users list.
- Thread-safe client management.
- Exception handling.
- Graceful client disconnection.
- Line-based communication protocol.

3. Java Classes

| Class | Purpose |
|---|---|
| ChatServer.java | Manages connections, thread pool and broadcasting |
| ClientHandler.java | Processes individual client requests and commands |
| ChatClient.java | Sends commands and receives server messages |

4. System Architecture

The application follows the client-server architecture. The server listens for incoming TCP connections and assigns each connection to a worker thread using ExecutorService.

Connected clients are managed using ConcurrentHashMap to ensure thread-safe access and username uniqueness.

Each client uses a background thread to receive messages while accepting user input.

5. Communication Protocol

The application implements a line-based TCP communication protocol.

| Command | Example | Description |
|---|---|---|
| JOIN | JOIN Samim | Registers a unique username |
| MSG | MSG Hello | Broadcasts a message |
| USERS | USERS | Displays connected users |
| QUIT | QUIT | Disconnects from the server |

Each command is terminated by a newline character. Invalid commands and duplicate usernames generate error messages.

6. Network Configuration

| Parameter | Value |
|---|---|
| Transport protocol | TCP |
| Server address | 127.0.0.1 |
| Server port | 5000 |
| Worker threads | 10 |
| Connection timeout | 5000 milliseconds |
| Interface | Console |

7. Exception Handling

The application handles connection refusal, connection timeouts, I/O errors, invalid commands and duplicate usernames.

Try-with-resources is used to close socket and stream resources automatically.

Disconnected users are removed from the connected clients collection.

8. Program Execution

8.1. Server Execution

![Server Execution](Server-Execution.png)

8.2. Message Broadcasting

![Message Broadcasting](Message-Broadcasting.png)

8.3. Online Users

![Online Users](Online-Users.png)

8.4. Error Handling

![Error Handling](Error-Handling.png)

8.5. Client Disconnection

![Client Disconnection](Client-Disconnection.png)

9. Technologies Used

- Java
- TCP Socket
- ServerSocket
- Runnable Interface
- ExecutorService
- ConcurrentHashMap
- BufferedReader
- PrintWriter
- Apache NetBeans IDE

10. Conclusion

This assignment demonstrates practical TCP socket programming, multi-client communication, concurrent processing and application protocol design in Java. It provides a foundation for developing more advanced client-server applications.

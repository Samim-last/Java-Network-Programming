Network Programming – Assignment 09

Student: Ahmad Samim Hasanzada  
Lecturer: Dr. Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 09

1. Introduction

This assignment demonstrates Java Input and Output (I/O) through a TCP file-transfer application. The application allows a client to transfer binary files to a server using buffered streams and a structured binary communication protocol.

2. Application Features

- TCP-based file transfer.
- Filename and file size transmission.
- Buffered binary file processing.
- Real-time transfer progress.
- File size and filename validation.
- Duplicate file prevention.
- Automatic destination folder creation.
- Exception handling and resource cleanup.

3. Java Classes

| Class | Purpose |
|---|---|
| FileTransferServer.java | Receives, validates and stores files |
| FileTransferClient.java | Reads and transfers files to the server |

4. System Architecture

```
     Original File
           |
           v
  FileTransferClient
           |
     TCP Connection
       Port 5002
           |
           v
  FileTransferServer
           |
           v
    received_files/
```

5. Communication Protocol

The application uses a binary protocol over TCP.

| Order | Direction | Data | Method |
|---|---|---|---|
| 1 | Client to Server | Filename | writeUTF() |
| 2 | Client to Server | File size | writeLong() |
| 3 | Server to Client | READY or ERROR | writeUTF() |
| 4 | Client to Server | File content | write() |
| 5 | Server to Client | Success confirmation | writeUTF() |

File content is transmitted only after the server validates the metadata and returns READY.

6. Network Configuration

| Parameter | Value |
|---|---|
| Protocol | TCP |
| Server address | 127.0.0.1 |
| Server port | 5002 |
| Buffer size | 8192 bytes |
| Maximum file size | 50 MiB |
| Connection timeout | 5 seconds |
| Socket read timeout | 30 seconds |
| Destination folder | received_files |

7. Java I/O Classes

| Class | Purpose |
|---|---|
| DataInputStream | Reads binary data and metadata |
| DataOutputStream | Writes binary data and metadata |
| BufferedInputStream | Improves input efficiency |
| BufferedOutputStream | Improves output efficiency |
| Path | Represents filesystem paths |
| Files | Manages file operations |
| Scanner | Receives user input |

8. Error Handling and Security

The application validates filenames and file sizes before accepting transfers. Existing files are protected against overwriting.

Temporary files are used during reception to prevent incomplete files from being stored as successful transfers.

The application handles IOException, EOFException, ConnectException, SocketTimeoutException and InvalidPathException.

Try-with-resources ensures that streams and sockets are closed appropriately.

9. Testing Report

| Test Scenario | Expected Result |
|---|---|
| Successful transfer | File received successfully |
| File verification | Matching file sizes |
| Invalid file path | Error message displayed |
| Duplicate file | Transfer rejected |
| Oversized file | Transfer rejected |
| Interrupted transfer | Incomplete temporary file removed |

10. Program Execution

10.1. Server Execution

![Server Execution](Server-Execution.png)

10.2. Client Execution

![Client Execution](Client-Execution.png)

10.3. Received File

![Received File](Received-File.png)

10.4. Error Handling

![Error Handling](Error-Handling.png)

11. Technologies Used

- Java
- TCP Socket
- ServerSocket
- DataInputStream
- DataOutputStream
- BufferedInputStream
- BufferedOutputStream
- Java NIO
- Apache NetBeans IDE

12. Conclusion

This assignment demonstrates the practical implementation of Java I/O in network programming through binary file transmission, buffered streams, protocol framing, input validation and safe resource management.

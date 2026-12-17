Network Programming – Assignment 05

Student: Ahmad Samim Hasanzada  
Lecturer: Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 05

1. Introduction

This assignment demonstrates exception handling in Java by developing a Network Connection Tester that validates user input, resolves hostnames, establishes TCP connections and handles network-related exceptions.

2. Application Features

- Accepts hostname, port and connection timeout.
- Validates user input.
- Resolves hostnames using InetAddress.
- Establishes actual TCP connections using Socket.
- Supports configurable connection timeout.
- Handles different exceptions separately.
- Provides user-friendly error messages and developer diagnostics.
- Automatically closes resources using try-with-resources.

3. Exception Handling

| Exception | Purpose |
|---|---|
| NumberFormatException | Handles non-numeric input |
| IllegalArgumentException | Handles invalid input values |
| UnknownHostException | Handles hostname resolution failures |
| ConnectException | Handles connection failures |
| SocketTimeoutException | Handles connection timeouts |
| IOException | Handles general network I/O errors |

4. Resource Management

The application uses try-with-resources to automatically close sockets and input resources, preventing resource leaks.

The finally block displays a completion message regardless of whether the connection succeeds or fails.

5. Input Validation

- Hostname must not be empty.
- Port must be numeric and between 1 and 65535.
- Timeout must be numeric and greater than zero.

6. Program Execution and Testing

6.1. Successful Connection

![Successful Execution](Successful-Execution.png)

6.2. Invalid Port

![Invalid Port](Invalid-Port.png)

6.3. Unknown Hostname

![Unknown Host](Unknown-Host.png)

6.4. Connection Refused

![Connection Refused](Connection-Refused.png)

7. Test Results

| Test Scenario | Result |
|---|---|
| Successful connection | Passed |
| Invalid port | Passed |
| Unknown hostname | Passed |
| Connection refused | Passed |

8. Technologies Used

- Java
- Java Networking API
- Java Exception Handling
- TCP/IP
- Apache NetBeans IDE

9. Conclusion

This assignment demonstrates practical exception handling, input validation, hostname resolution, TCP communication and automatic resource management in Java. These techniques improve the reliability and robustness of network applications.

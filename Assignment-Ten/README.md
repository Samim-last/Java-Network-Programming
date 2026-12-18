Network Programming – Assignment 10

Student: Ahmad Samim Hasanzada  
Lecturer: Dr. Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 10

1. Introduction

This assignment demonstrates the implementation of a network-based Student Management System using TCP sockets and Java Database Connectivity (JDBC). The application allows clients to manage student records through a server connected to an SQLite database.

2. Application Features

- TCP client-server communication.
- Automatic database and table creation.
- Complete CRUD operations.
- Multiple client support using a fixed thread pool.
- Parameterized SQL queries using PreparedStatement.
- DAO architecture.
- Input validation and exception handling.
- Persistent data storage.
- Console-based user interface.

3. Java Classes

| Class | Purpose |
|---|---|
| Student.java | Represents student records |
| DatabaseConnection.java | Manages database connectivity |
| StudentDAO.java | Performs database operations |
| StudentServer.java | Processes client requests |
| StudentClient.java | Provides an interactive console interface |

4. System Architecture

```text
       StudentClient
             |
      TCP Connection
        Port 5003
             |
       StudentServer
             |
        StudentDAO
             |
    DatabaseConnection
             |
        JDBC Driver
             |
      SQLite Database
```

The client communicates exclusively with the server. Database operations are performed through the DAO layer without direct database access from the client.

5. Communication Protocol

The application uses a line-based, pipe-separated communication protocol.

| Command | Format | Purpose |
|---|---|---|
| ADD | ADD\|name\|email\|department | Add a student |
| FIND | FIND\|id | Find a student |
| LIST | LIST | Display all students |
| UPDATE | UPDATE\|id\|name\|email\|department | Update student information |
| DELETE | DELETE\|id | Delete a student |
| QUIT | QUIT | Disconnect from the server |

The server returns success or error responses. Each response terminates with an END marker.

6. Database Schema

Database: students.db

Table: students

| Column | Data Type | Constraint |
|---|---|---|
| id | INTEGER | Primary Key, Auto Increment |
| name | TEXT | NOT NULL |
| email | TEXT | UNIQUE, NOT NULL |
| department | TEXT | None |
| created_at | TIMESTAMP | Default Current Timestamp |

7. Network Configuration

| Parameter | Value |
|---|---|
| Protocol | TCP |
| Server address | 127.0.0.1 |
| Server port | 5003 |
| Worker threads | 5 |
| Database | SQLite |
| JDBC driver | SQLite JDBC 3.36.0.3 |
| Interface | Console |

8. JDBC Components

| Component | Purpose |
|---|---|
| DriverManager | Establishes database connections |
| Connection | Represents a database session |
| Statement | Executes fixed SQL statements |
| PreparedStatement | Executes parameterized SQL queries |
| ResultSet | Retrieves database records |
| SQLException | Handles database errors |

9. Security and Error Handling

- PreparedStatement reduces SQL injection risks.
- Duplicate email addresses are rejected.
- Student information is validated before database operations.
- Invalid student IDs are handled appropriately.
- Database access is restricted to the server-side application architecture.
- Try-with-resources ensures proper resource cleanup.
- SQL and network exceptions are handled.

10. Testing Report

| Test Scenario | Expected Result |
|---|---|
| Add student | Student added successfully |
| Find student | Student information displayed |
| List students | All records displayed |
| Update student | Student information updated |
| Delete student | Student removed |
| Duplicate email | Error message displayed |
| Invalid student ID | Request rejected |
| Missing student | Student not found |
| Client disconnection | Connection closed |

11. Running the Application

- Add sqlite-jdbc-3.36.0.3.jar to the project libraries.
- Run StudentServer.java.
- Run StudentClient.java.
- Select an operation from the console menu.
- The SQLite database is created automatically.

JDBC Driver:
https://repo.maven.apache.org/maven2/org/xerial/sqlite-jdbc/3.36.0.3/sqlite-jdbc-3.36.0.3.jar

12. Program Execution

12.1. Server Execution

![Server Execution](Server-Execution.png)

12.2. CRUD Operations

![CRUD Operations](CRUD-Operations.png)

12.3. Student List

![Student List](Student-List.png)

12.4. Error Handling

![Error Handling](Error-Handling.png)

13. Technologies Used

- Java
- TCP Sockets
- JDBC
- SQLite
- SQL
- PreparedStatement
- DAO Pattern
- ExecutorService
- Apache NetBeans IDE

14. Conclusion

This assignment demonstrates the integration of database connectivity with Java network programming. The application combines TCP communication, persistent data storage, CRUD operations, parameterized SQL queries and separation of concerns through the DAO architecture.

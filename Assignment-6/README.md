Network Programming – Assignment 06

Student: Ahmad Samim Hasanzada  
Lecturer: Dr. Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 06

1. Introduction

This assignment demonstrates multithreading and synchronization in Java by developing a Multi-Client Task Simulator that processes multiple client tasks concurrently using a fixed thread pool.

2. Application Features

- Simulates 20 client tasks.
- Uses five reusable worker threads.
- Implements Runnable for client tasks.
- Maintains a thread-safe completed client counter.
- Maintains a thread-safe collection of active clients.
- Displays worker thread names and task status.
- Implements orderly thread pool shutdown.

3. Java Classes

| Class | Purpose |
|---|---|
| ClientTask.java | Simulates individual client tasks |
| MultiClientSimulator.java | Manages tasks, thread pool and shared resources |

4. Race Conditions

A race condition occurs when multiple threads access or modify shared data concurrently, causing unpredictable or incorrect results.

For example, multiple threads incrementing an ordinary shared counter may cause lost increments.

5. Synchronization and Thread Safety

Synchronization ensures safe access to shared resources during concurrent execution.

This application uses the following thread-safe utilities:

- AtomicInteger: Ensures atomic updates to the completed client counter.
- ConcurrentHashMap.newKeySet(): Maintains a thread-safe collection of active client IDs.

These utilities prevent unsafe concurrent modifications without requiring explicit synchronized blocks.

6. Thread Pool

A thread pool is a collection of reusable worker threads that execute submitted tasks.

This application uses ExecutorService with a fixed pool of five threads to process 20 client tasks efficiently while controlling resource consumption.

7. Orderly Shutdown

The application uses shutdown() to stop accepting new tasks and awaitTermination() to wait for submitted tasks to finish.

The shutdownNow() method is used when termination exceeds the specified waiting period or the main thread is interrupted.

8. Program Execution

8.1. Concurrent Client Execution

![Concurrent Execution](Concurrent-Execution.png)

8.2. Final Results

![Final Results](Final-Results.png)

9. Test Results

| Test Scenario | Result |
|---|---|
| Total submitted clients | 20 |
| Worker threads | 5 |
| Completed clients | 20 |
| Remaining active clients | 0 |
| Thread pool termination | Successful |

10. Technologies Used

- Java
- Runnable Interface
- ExecutorService
- AtomicInteger
- ConcurrentHashMap
- Apache NetBeans IDE

11. Conclusion

This assignment demonstrates multithreading, race condition prevention, thread-safe resource management and controlled concurrent task execution. These concepts provide a foundation for developing multi-client network servers.

The application simulates client processing without establishing actual network connections.

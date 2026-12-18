Network Programming – Assignment 11

Student: Ahmad Samim Hasanzada  
Lecturer: Dr. Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 11

Project: Distributed Architecture for a University Course Registration System

1. Introduction

This assignment presents a distributed architecture for a university course registration system. The proposed system allows students to register for courses, teachers to view enrolled students, and administrators to manage academic information.

The system uses a three-tier architecture to improve scalability, availability, security and maintainability.

2. System Objectives

- Provide centralized course registration services.
- Support multiple concurrent users.
- Maintain accurate student and course records.
- Prevent duplicate registrations and course overbooking.
- Ensure secure access to academic information.
- Improve system performance and availability.

3. System Architecture

The proposed system consists of three main tiers: presentation, application and data.

![System Architecture](Architecture-Diagram.png)

4. Architecture Components

| Component | Responsibility |
|---|---|
| Student Client | Browse and register for courses |
| Teacher Client | View courses and enrolled students |
| Administrator Client | Manage academic records |
| Load Balancer | Distribute incoming requests |
| Application Server | Process requests and business rules |
| Authentication Module | Verify user identities and permissions |
| Database | Store permanent academic records |
| Shared Cache | Store temporary sessions and frequently accessed information |

5. Three-Tier Architecture

5.1. Presentation Tier

The presentation tier provides a web-based interface for students, teachers and administrators. It collects user input and communicates with the application server.

5.2. Application Tier

The application tier contains Java-based services responsible for authentication, course management, registration, input validation and business rules.

Multiple application server instances can operate independently behind a load balancer.

5.3. Data Tier

The data tier manages permanent and temporary information using a relational database and a shared cache.

Database access is performed through JDBC and a repository layer.

6. Communication Protocols

| Communication | Protocol or Technology |
|---|---|
| Client to Load Balancer | HTTPS |
| Load Balancer to Application Server | HTTPS |
| Client Request Format | REST API / JSON |
| Application Server to Database | JDBC |
| Application Server to Cache | Redis Protocol |

The system primarily uses synchronous request-response communication because users require immediate confirmation of course registration operations.

7. State Management

| State | Storage Location |
|---|---|
| User sessions | Shared Redis storage |
| Student records | Database |
| Course information | Database |
| Registration records | Database |
| Frequently accessed course catalog | Redis cache |

Application servers remain stateless by storing session information externally. This allows requests from the same user to be processed by different server instances.

8. Database Design

| Table | Main Attributes |
|---|---|
| Users | id, username, password_hash, role |
| Students | id, user_id, name, department |
| Teachers | id, user_id, name, department |
| Courses | id, title, teacher_id, capacity |
| Registrations | id, student_id, course_id, registration_date |

Primary keys, foreign keys and unique constraints maintain data integrity. A unique constraint on student_id and course_id prevents duplicate registrations.

9. Load Balancing

A load balancer distributes incoming requests among available application servers using the Round Robin strategy.

Health checks identify unavailable server instances and prevent requests from being forwarded to failed servers.

10. Caching

Redis is used to cache frequently accessed course information and store user sessions.

Caching reduces database workload and improves response time.

Cached course information is refreshed or invalidated when relevant records change. Final registration decisions always use authoritative database information rather than cached seat availability.

11. Failure Handling

- Connection and response timeouts.
- Limited retries with backoff for safe operations.
- Application server health checks.
- Automatic routing to healthy servers.
- Database replication and regular backups.
- Transaction rollback when registration fails.
- Error logging and system monitoring.

Registration requests use unique request identifiers to support safe retries and prevent duplicate processing.

12. Security Architecture

- HTTPS encryption for network communication.
- User authentication using secure password hashing.
- Role-based authorization.
- Secure session management.
- Input validation on the application server.
- PreparedStatement for database operations.
- Restricted database and cache access.
- Logging of important security events.

Clients cannot directly access the database or cache. Authentication and authorization are enforced at the application tier.

13. Scalability, Availability and Consistency

13.1. Scalability

Horizontal scaling is achieved by adding application server instances. Caching reduces repeated database queries and improves performance during registration periods.

13.2. Availability

Multiple application servers, health checks, redundant load balancers, database replication and backups reduce the impact of component failures.

13.3. Consistency

Strong consistency is required for course registration and seat availability.

Database transactions and appropriate locking ensure that concurrent registration requests cannot exceed course capacity.

Eventual consistency is acceptable for non-critical cached information, such as course descriptions.

14. Two-Tier vs Three-Tier Architecture

| Feature | Two-Tier | Three-Tier |
|---|---|---|
| Structure | Client and Database/Server | Client, Application and Data |
| Business logic | Often client-side | Application server |
| Database access | May be direct | Through application server |
| Scalability | More limited | Supports independent scaling |
| Security | More difficult to centralize | Centralized access control |
| Maintenance | Client updates may be required | Centralized business logic |
| Complexity | Lower | Higher |

The three-tier architecture is selected because a university course registration system must support multiple concurrent users, centralized business rules, secure database access and future expansion.

15. Proposed Technologies

| Component | Technology |
|---|---|
| Presentation | Web Browser |
| Application | Java |
| Communication | HTTPS / REST API |
| Database Connectivity | JDBC |
| Database | MySQL |
| Caching and Sessions | Redis |
| Load Balancer | Nginx |
| Authentication | Session-Based Authentication |

16. Conclusion

The proposed distributed architecture provides a scalable, secure and maintainable foundation for a university course registration system.

By combining three-tier architecture, load balancing, caching, centralized authentication and database transactions, the system is designed to support concurrent users while maintaining data integrity and service availability.

This assignment represents a conceptual architecture design rather than an implemented software application.

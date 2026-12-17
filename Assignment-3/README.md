Network Programming – Assignment 03

Student: Ahmad Samim Hasanzada  
Lecturer: Roheed Khaliqyar  
Subject: Network Programming with Java  
Assignment: 03

1. Introduction

This assignment demonstrates network fundamentals, network reference models, communication protocols, DNS resolution and network diagnostic commands using Java and Windows CMD.

2. OSI and TCP/IP Models

```
       OSI Model             TCP/IP Model
+---------------------+  +---------------------+
| 7. Application      |  |                     |
+---------------------+  |                     |
| 6. Presentation     |  | Application         |
+---------------------+  |                     |
| 5. Session          |  |                     |
+---------------------+  +---------------------+
| 4. Transport        |  | Transport           |
+---------------------+  +---------------------+
| 3. Network          |  | Internet            |
+---------------------+  +---------------------+
| 2. Data Link        |  |                     |
+---------------------+  | Network Access      |
| 1. Physical         |  |                     |
+---------------------+  +---------------------+
```

The OSI model divides network communication into seven layers, while the TCP/IP model organizes communication into four layers and represents the practical architecture of the Internet.

3. Common Network Protocols

| Protocol | Application Purpose | Default Port |
|---|---|---|
| HTTP | Web communication | TCP 80 |
| HTTPS | Secure web communication | TCP 443 |
| DNS | Domain name resolution | UDP/TCP 53 |
| SMTP | Sending emails | TCP 25 |
| POP3 | Retrieving emails | TCP 110 |
| IMAP | Accessing and managing emails | TCP 143 |

4. Java DNS Resolver

The DNSResolver application accepts a hostname from the user and displays all available IP addresses returned by InetAddress.getAllByName(). It also handles unknown hostnames using UnknownHostException.

5. Program Execution

Successful hostname resolution:

![Successful Execution](Successful-Execution.png)

Unknown hostname error handling:

![Error Handling](Error-Handling.png)

6. Network Diagnostic Commands

IP configuration:

![IP Configuration](IP-Configuration.png)

DNS lookup:

![DNS Lookup](DNS-Lookup.png)

Trace route:

![Trace Route](Trace-Route.png)

7. Explanation of Network Diagnostics and Network Layers

The ipconfig, nslookup and tracert commands help users understand how different network layers contribute to communication between devices.

The ipconfig command displays network interface configurations, including IP addresses, subnet masks and default gateways. These values are primarily related to the Network layer of the OSI model and the Internet layer of the TCP/IP model. Network interfaces also connect to the Data Link and Physical layers, which are responsible for local network communication and signal transmission.

The nslookup command queries the Domain Name System to obtain IP addresses associated with domain names. DNS operates at the Application layer and commonly uses UDP or TCP port 53 at the Transport layer. The returned IP addresses are used by applications to communicate with destination hosts through the Network layer.

The tracert command identifies visible intermediate routers along the communication path between a source and a destination. It demonstrates the responsibilities of the Network layer, particularly IP addressing, packet forwarding and routing. Some intermediate routers may not respond to diagnostic requests, resulting in timeout messages.

The Java DNSResolver application operates at the Application layer. It uses Java networking APIs and the operating system's name-resolution facilities to obtain IP addresses. The application depends on underlying network services without directly managing physical transmission or packet routing.

Together, these commands demonstrate how network layers cooperate to provide communication. Each layer performs specific responsibilities, allowing applications to exchange information across interconnected networks.

8. Technologies Used

- Java
- Apache NetBeans IDE
- InetAddress
- Scanner
- Windows Command Prompt

9. Conclusion

This assignment demonstrates the relationship between network theory, Java network programming, DNS resolution and practical network diagnostics.

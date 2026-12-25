# Java Enterprise Application Development (MCA Semester III)

Coursework, practical programs, and enterprise Java demonstrations for **MCA Semester III — Java Enterprise Application Development**.

## Modules

| Module | Topics Covered | Highlights |
| --- | --- | --- |
| [`Unit-01`](Unit-01/) | Core Java fundamentals, array reflection, JLS rules, strings, matrices | `ArrayClass`, `Myths`, `StringCompression`, `NORM`, `Unit1Runner` |
| [`Unit-02`](Unit-02/) | Exception handling, Collections, inner classes, overriding, multithreading | `CustomException`, `CollectionsArrayList`, `PVRScreenBooking`, `ThreadRace` |
| [`Unit-03`](Unit-03/) | JavaBeans introspection, dynamic class loading, JSP, SQLite JDBC, Maven | `BeanIntrospectionExample`, `JSP/`, `SqliteExample01`, `mavenproject1/` |
| [`AdaptorPatternDemo`](AdaptorPatternDemo/) | Structural design pattern (Adapter) | `MediaPlayer`, `MediaAdapter`, `AudioPlayer`, `AdapterPatternDemo` |
| [`DataStructures`](DataStructures/) | Arrays, strings, and linked list problems | `ArrayIntersection`, `FirstNonRepeating`, `RemoveDuplicates`, `ReverseLinkedList02` |
| [`JDBC Practice`](JDBC%20Practice/) | PostgreSQL database connectivity with JDBC | `Demo.java` |
| [`Java Hackathon`](Java%20Hackathon/) | Payment gateway simulation using `Serializable` JavaBeans | `UserBean`, `PaymentBean`, `TransactionBean`, `NotificationBean`, `PaymentGateway` |

## Getting Started

### Prerequisites
- **JDK 17+**
- **Maven** (for `Unit-03/mavenproject1`)
- **JDBC Drivers** (PostgreSQL / SQLite) for database modules
- **Servlet Container** (e.g., Apache Tomcat) for `Unit-03/JSP`

### Compile & Run
```bash
# Example: compile and run Unit 1 interactive runner
cd "Java Enterprise Application Development/Unit-01"
javac -d out programs/*.java
java -cp out programs.Unit1Runner --all
```

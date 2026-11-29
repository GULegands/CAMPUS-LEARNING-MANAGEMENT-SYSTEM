# EduJarPlatform

**EduJarPlatform** is a Java web-based learning platform built with **Maven**, **Java Servlets & JSP**, **JDBC**, and **MySQL**, structured for development in **Visual Studio Code** and deployment on **Apache Tomcat 10**. Designed with a dark-indigo learning interface, the application organizes course browsing, authentication, and seat enrollments into clear architectural layers aligned with object-oriented design, concurrency control, and relational data access.

---

## Key Features & Architecture Mapping

* **Object-Oriented Design:**
  * Abstract `User` base model extended by `Student` and `Instructor` subclasses with polymorphic dashboard behavior.
  * Domain models for `Course` and `Enrollment`, custom `CoursePlatformException` error handling, and the `GenericDao<T, ID>` interface.
* **Collections & Generics:**
  * Type-safe collections and utilities including `List<Course>`, `ArrayList<>`, `Optional<T>`, and `ConcurrentHashMap<Integer, ReentrantLock>` across DAO, service, and servlet layers.
* **Multithreading & Synchronization:**
  * `EnrollmentService` coordinates concurrent enrollment requests using a fixed thread pool (`ExecutorService`) and per-course `ReentrantLock` synchronization to keep seat updates safe under contention.
* **JDBC & Persistence Layer:**
  * `DBConnection` loads database configuration from `db.properties`, while `CourseDao` and `EnrollmentDao` execute parameterized SQL with `PreparedStatement` and `ResultSet`, using explicit `commit()` and `rollback()` transaction boundaries.
* **Web & View Layer:**
  * Request filtering and routing handled by `AuthFilter`, `HomeServlet`, `CourseServlet`, `EnrollServlet`, and `LoginServlet`, rendering `index.jsp`, `courses.jsp`, and `login.jsp` styled with `style.css`.
* **Course Catalog & Categories:**
  * Supports browsing and filtering courses across categories including **Finance**, **Development**, **Data Science**, **Design**, and **Cloud**, backed by the `edujar_db` database (`users`, `courses`, and `enrollments` tables).

---

## Project Structure

```text
EduJarPlatform/
├── pom.xml
├── schema.sql
└── src/
    └── main/
        ├── java/com/edujar/
        │   ├── dao/
        │   │   ├── CourseDao.java
        │   │   ├── EnrollmentDao.java
        │   │   └── GenericDao.java
        │   ├── exception/
        │   │   └── CoursePlatformException.java
        │   ├── model/
        │   │   ├── Course.java
        │   │   ├── Enrollment.java
        │   │   ├── Instructor.java
        │   │   ├── Student.java
        │   │   └── User.java
        │   ├── service/
        │   │   └── EnrollmentService.java
        │   ├── servlet/
        │   │   ├── CourseServlet.java
        │   │   ├── EnrollServlet.java
        │   │   ├── HomeServlet.java
        │   │   └── LoginServlet.java
        │   └── util/
        │       ├── AuthFilter.java
        │       └── DBConnection.java
        ├── resources/
        │   └── db.properties
        └── webapp/
            ├── WEB-INF/
            ├── courses.jsp
            ├── index.jsp
            ├── login.jsp
            └── style.css
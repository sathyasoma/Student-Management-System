# Student Management System

A Java-based web application for managing student records with user authentication, database connectivity, and CRUD operations.

## 📌 Project Overview

The Student Management System is a web-based application developed using Java EE technologies.

It demonstrates how to build a dynamic Java web application using Servlets, JSP, JDBC, and MySQL with a layered architecture.

The application provides student registration, login, and student record management functionality.

## 🚀 Features

- Student Registration
- User Login and Logout
- Session Management
- Add Student Records
- View Student Details
- Update Student Information
- Delete Student Records
- MySQL Database Integration
- DAO and Service Layer Architecture
- Exception Handling
- Server-side Request Processing

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend Programming |
| Servlets | Request Handling |
| JSP | Dynamic Web Pages |
| JDBC | Database Connectivity |
| MySQL | Relational Database |
| Apache Tomcat 9 | Web Application Server |
| HTML5 | Page Structure |
| CSS3 | Page Styling |
| JSTL / EL | JSP Page Rendering |
| Eclipse IDE | Development Environment |

## 🏗️ Application Architecture

The application follows a layered MVC architecture.

```text
             Client / Browser
                    |
                    v
                  JSP
                    |
                    v
                 Servlet
                    |
                    v
                 Service
                    |
                    v
                   DAO
                    |
                    v
                  JDBC
                    |
                    v
                  MySQL
```

### Layer Responsibilities

- **JSP:** Displays dynamic content and user interfaces.
- **Servlet:** Handles incoming HTTP requests.
- **Service:** Contains application business logic.
- **DAO:** Performs database operations.
- **Model:** Represents application data.
- **Database:** Stores student and user information.

## 📂 Project Structure

```text
Student-Management-System
│
├── src
│   └── main
│       ├── java
│       │   └── com.sms
│       │       ├── controller
│       │       ├── service
│       │       ├── dao
│       │       ├── model
│       │       ├── exception
│       │       └── util
│       │
│       └── webapp
│           ├── WEB-INF
│           │   └── web.xml
│           ├── login.jsp
│           ├── register.jsp
│           └── dashboard.jsp
│
└── README.md
```

*Note: Adjust the folder structure according to the actual repository.*

## ⚙️ Prerequisites

Install the following software before running the application:

- JDK 17
- Eclipse IDE
- Apache Tomcat 9
- MySQL Server
- MySQL JDBC Driver

## 🗄️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE student_management;
```

Configure your database connection details in the project's database utility class.

Example:

```java
String url = "jdbc:mysql://localhost:3306/student_management";
String username = "root";
String password = "your_password";
```

Update the username and password according to your local MySQL configuration.

## ▶️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/sathyasoma/Student-Management-System.git
```

2. Open Eclipse IDE.

3. Import the project as an existing Dynamic Web Project or Maven Web Application, depending on its actual configuration.

4. Configure Apache Tomcat 9.

5. Create the MySQL database and configure the connection.

6. Add the MySQL JDBC driver if it is not already configured.

7. Deploy the project on Tomcat Server.

8. Start the server and open the application in your browser.

Example:

```text
http://localhost:8080/Student-Management-System/
```

Replace the context path with your actual deployed application name.

## 🔐 Security & Application Handling

The project demonstrates:

- Login authentication
- Session management
- Session invalidation during logout
- Password hashing (if implemented)
- Input validation
- Exception handling
- Separation of application layers

## 🎯 Learning Outcomes

This project demonstrates practical understanding of:

- Java Web Application Development
- Servlet Lifecycle and Request Handling
- JSP and JSTL
- JDBC Database Operations
- MVC Architecture
- DAO and Service Layer Design
- Session Management
- CRUD Operations
- MySQL Integration
- Deploying Java Applications on Apache Tomcat

## 👨‍💻 Author

**Sathya Soma**

Java & Python Full Stack Trainer | Software Developer

GitHub: https://github.com/sathyasoma

---

⭐ If you find this project useful, feel free to explore the source code and provide feedback.

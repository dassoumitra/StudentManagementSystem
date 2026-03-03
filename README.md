# Student Management System

A desktop-based Student Management System developed using **Java Swing** and **MySQL**.
This project demonstrates practical implementation of JDBC connectivity and full CRUD operations within a structured GUI application.

---

## Overview

The application allows users to manage student records through an intuitive desktop interface. It connects to a MySQL database using JDBC and performs secure database operations using `PreparedStatement`.

This project is suitable for learning:

* Java Swing GUI development
* JDBC database integration
* SQL table design
* CRUD application architecture

---

## Key Features

* Create new student records
* Retrieve and manage stored records
* Update existing student information
* Delete student entries
* Date handling using SQL `DATE` format
* Structured and maintainable code design

---

## Technology Stack

* **Language:** Java
* **UI Framework:** Swing
* **Database:** MySQL
* **Connectivity:** JDBC
* **IDE:** IntelliJ IDEA (or any Java IDE)

---

## Project Structure

```text
StudentManagementSystem/
│
├── Main.java
├── DBConnection.java
├── StudentForm.java
└── README.md
```

### Main.java

Application entry point. Launches the Swing UI.

### DBConnection.java

Manages database connectivity using JDBC.

### StudentForm.java

Implements the graphical interface and CRUD logic.

---

## Database Configuration

### 1. Create Database

```sql
CREATE DATABASE student_management;
USE student_management;
```

### 2. Create Table

```sql
CREATE TABLE student (
    roll BIGINT PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    email VARCHAR(50) NOT NULL,
    gender VARCHAR(10) CHECK (gender IN ('Male', 'Female', 'Other')),
    contact VARCHAR(20),
    dob DATE,
    address VARCHAR(100)
);
```

---

## Application Setup

1. Install and start MySQL Server.
2. Create the database and table using the SQL script above.
3. Add MySQL Connector/J to your project libraries.
4. Configure database credentials in `DBConnection.java`:

```java
String url = "jdbc:mysql://localhost:3306/student_management";
String user = "root";
String password = "your_password";
```

5. Run `Main.java` to launch the application.

---

## Data Validation Guidelines

* Date format must follow `yyyy-mm-dd`.
* Roll number must be numeric.
* Contact number is stored as `VARCHAR` to avoid numeric overflow.
* Gender values must match: `Male`, `Female`, or `Other`.

---

## Future Enhancements

* Display records in JTable
* Implement search functionality
* Add form validation with user-friendly error messages
* Refactor using DAO pattern
* Improve UI with layout managers

---

## Purpose

This project is intended for academic learning and practical understanding of Java desktop applications integrated with relational databases.

---

## License

This project is open for educational and learning purposes.

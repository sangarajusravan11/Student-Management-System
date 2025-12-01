📘 Student Management System – Java + MySQL

A console-based Student Management System built using Java, JDBC, and MySQL.
This project allows users to perform all CRUD operations on student records.


---

🚀 Features

Add new student

View all students

Search student by ID

Update existing student details

Delete a student

MySQL database storage

JDBC-based database connectivity



---

🛠 Technologies Used

Java

MySQL

JDBC (MySQL Connector/J)

IntelliJ IDEA

---

📂 Project Structure

src/
 └── project/
      ├── Main.java
      ├── Student.java
      ├── StudentDAO.java
      └── DBConnection.java
out/
 └── (compiled .class files)


---

🗄 Database Schema

Run the following SQL commands:

CREATE DATABASE student_db;
USE student_db;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    branch VARCHAR(50),
    semester INT,
    marks DOUBLE
);


---

▶ How to Run

1. Install MySQL and create the database using above SQL script


2. Add mysql-connector-j.jar to your project libraries


3. Update DB username/password in DBConnection.java


4. Run Main.java




---

📚 Learning Outcomes

JDBC Database Connectivity

CRUD operations

Java OOP Concepts

Modular Programming

SQL basics



---

⭐ Author

Sravan Kumar

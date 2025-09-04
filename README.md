# Student Management System (Console - Java + JDBC + MySQL)

This is a **console-based** Student Management System implemented in Java using JDBC and MySQL.
It supports full CRUD operations: **Add**, **View**, **Update**, **Delete** students via console menu.

## Project Structure
```
StudentManagementSystem_Console/
├── src/
│   ├── DBConnection.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── Main.java
├── lib/
│   └── mysql-connector-j.jar (download manually)
├── sql/
│   └── studentdb.sql
└── README.md
```

## Setup Instructions

1. **Install Java JDK** (version 8 or above).
2. **Install MySQL** and create database using the script in `sql/studentdb.sql`:
   ```sql
   -- run this in MySQL client
   CREATE DATABASE studentdb;
   USE studentdb;
   CREATE TABLE students (
       id INT PRIMARY KEY AUTO_INCREMENT,
       name VARCHAR(100),
       rollno VARCHAR(50),
       course VARCHAR(50),
       marks INT
   );
   ```
3. **Download MySQL JDBC Driver** (`mysql-connector-j-x.x.x.jar`) from MySQL website and place it in the `lib/` folder.
4. **Compile the project** (example commands):
   ```bash
   cd StudentManagementSystem_Console/src
   javac -cp ".:../lib/mysql-connector-j.jar" *.java
   ```
   On Windows use `;` instead of `:`:
   ```bash
   javac -cp ".;..\lib\mysql-connector-j.jar" *.java
   ```
5. **Run the program**:
   ```bash
   java -cp ".:../lib/mysql-connector-j.jar" Main
   ```
   On Windows:
   ```bash
   java -cp ".;..\lib\mysql-connector-j.jar" Main
   ```

6. When program prompts for DB credentials, enter your MySQL username and password.

## Notes
- Replace `mysql-connector-j.jar` with the exact jar filename you downloaded.
- Make sure MySQL server is running.

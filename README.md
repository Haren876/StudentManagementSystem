# Student Management System

A console-based Student Management System developed using Core Java, JDBC, and MySQL. The application allows users to manage student records through database operations.

## Features

- Display all student records.
- Add new student records.
- Update student marks.
- Delete student records.
- Search students by ID.
- Retrieve student and department information using SQL JOIN.
- Use PreparedStatement for parameterized SQL queries.

## Technologies Used

- Java 17
- MySQL 8.0
- JDBC
- MySQL Connector/J 26.10.0
- Visual Studio Code

## Project Structure

```text
StudentManagementSystem/
├── database/
│   └── schema.sql
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── dao/
│   │   └── StudentDAO.java
│   ├── database/
│   │   └── DBConnection.java
│   ├── main/
│   │   └── StudentManagementApp.java
│   └── model/
│       └── Student.java
└── .gitignore
```

## Database Setup

1. Open MySQL Workbench.
2. Execute the SQL script available in `database/schema.sql`.
3. This creates the `student_management` database and its tables.
4. The database contains `students` and `departments` tables.

## Configuration

The application reads the MySQL password from the `DB_PASSWORD` environment variable.

On Windows Command Prompt, execute:

```cmd
set DB_PASSWORD=YOUR_MYSQL_PASSWORD
```

Replace the placeholder with your local MySQL password.

## Compilation and Execution

Open the terminal in the project root directory.

Compile:

```cmd
javac -cp "lib\mysql-connector-j-26.10.0.jar" -d out src\database\DBConnection.java src\model\Student.java src\dao\StudentDAO.java src\main\StudentManagementApp.java
```

Run:

```cmd
java -cp "out;lib\mysql-connector-j-26.10.0.jar" main.StudentManagementApp
```

## SQL Concepts Demonstrated

- CREATE DATABASE and CREATE TABLE
- PRIMARY KEY and FOREIGN KEY
- INSERT, SELECT, UPDATE and DELETE
- INNER JOIN
- WHERE clause
- Prepared statements through JDBC

## Learning Outcomes

- Understanding Java Database Connectivity (JDBC).
- Applying Object-Oriented Programming concepts.
- Implementing CRUD operations.
- Connecting Java applications with relational databases.
- Organizing code using model, DAO, database and main packages.

## Author

Developed as a Java and MySQL learning project.
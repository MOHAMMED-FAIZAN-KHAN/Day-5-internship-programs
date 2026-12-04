# Day 5 – JDBC Internship Programs

A Java JDBC project demonstrating database connectivity, prepared statements, CRUD operations, metadata, callable procedures, a console mini-project, and a Java Swing dashboard.

## ✨ Features

- MySQL database connection using JDBC
- Insert, view, update, and delete student records
- Prepared statements for safe SQL execution
- `ResultSetMetaData` demonstration
- Callable stored procedure demonstration
- Interactive console-based Student Management System
- Java Swing GUI dashboard for visual execution

## 🛠️ Technologies

- Java
- Java Swing
- JDBC
- MySQL 8
- MySQL Connector/J
- VS Code or Eclipse
- Windows PowerShell

## 📁 Project Structure

```text
Day_5-
├── .gitignore
├── README.md
├── Day_5
│   ├── JDBCPrograms
│   │   ├── Lib
│   │   │   └── mysql-connector-j-26.10.0.jar
│   │   ├── JDBCConnection.java
│   │   ├── InsertStudent.java
│   │   ├── DisplayStudent.java
│   │   ├── UpdateStudent.java
│   │   ├── DeleteStudent.java
│   │   ├── MetadataDemo.java
│   │   └── CallableDemo.java
│   └── Day_5_miniProject
│       ├── DBConnection.java
│       ├── StudentDB.java
│       ├── JDBCDashboard.java
│       └── schema.sql
```

## 🗄️ Database Configuration

The project uses the following MySQL configuration:

| Setting | Value |
|---|---|
| Host | `localhost` |
| Port | `3306` |
| Database | `studentdb` |
| Username | `root` |
| Password | `root` |

> Update `DBConnection.java` and the practical JDBC files if your MySQL username or password is different.

## 🚀 Database Setup

Start MySQL and run `schema.sql` using MySQL Workbench, or execute this setup in the MySQL terminal:

```sql
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    age INT,
    course VARCHAR(50),
    marks DOUBLE
);

INSERT INTO students (name, email, age, course, marks) VALUES
('Rahul Sharma', 'rahul@gmail.com', 20, 'Computer Science', 88.5),
('Priya Verma', 'priya@gmail.com', 21, 'Information Technology', 92.0),
('Amit Patel', 'amit@gmail.com', 22, 'Data Science', 84.75);

DROP PROCEDURE IF EXISTS getStudent;

DELIMITER $$
CREATE PROCEDURE getStudent()
READS SQL DATA
BEGIN
    SELECT id, name FROM students;
END$$
DELIMITER ;
```

Verify the setup:

```sql
USE studentdb;
SELECT * FROM students;
CALL getStudent();
DESCRIBE students;
```

## ▶️ Running the Programs

Open a terminal at the project root:

```powershell
cd "c:\Users\Student\OneDrive\Desktop\MF_KHAN\PROJECTS AND CODES\Day_5-"

$jar = Resolve-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"
```

Compile all practical and mini-project Java files:

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\*.java" "Day_5\Day_5_miniProject\*.java"
```

### Test Database Connection

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.JDBCConnection
```

### Insert a Student

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.InsertStudent
```

### Display Students

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.DisplayStudent
```

### Update a Student

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.UpdateStudent
```

### Delete a Student

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.DeleteStudent
```

### Show Table Metadata

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.MetadataDemo
```

### Run the Callable Procedure

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.CallableDemo
```

## 🖥️ Console Mini-Project

Compile and run the interactive student management system:

```powershell
javac -cp "$jar" `
  "Day_5\Day_5_miniProject\DBConnection.java" `
  "Day_5\Day_5_miniProject\StudentDB.java"

java -cp "$jar;." Day_5.Day_5_miniProject.StudentDB
```

The menu supports:

1. Add Student
2. View All Students
3. Search by ID
4. Search by Name
5. Update Student
6. Delete Student
7. View Table Metadata

## 🪟 Swing Interface

The Swing dashboard provides buttons for all JDBC operations.

Compile and run it:

```powershell
javac -cp "$jar" `
  "Day_5\Day_5_miniProject\DBConnection.java" `
  "Day_5\Day_5_miniProject\JDBCDashboard.java"

java -cp "$jar;." Day_5.Day_5_miniProject.JDBCDashboard
```

Dashboard buttons include:

- Test Connection
- Insert Student
- Display Students
- Update Student
- Delete Student
- Show Table Metadata
- Run Callable Procedure
- Open Mini Project
- Clear Output

## 🎓 Presentation / Demo Flow

Suggested order for demonstrating the project:

1. Start MySQL and open MySQL Workbench.
2. Show the `studentdb` database and `students` table.
3. Run `JDBCConnection.java` to test connectivity.
4. Run `InsertStudent.java`, then show the new row in MySQL.
5. Run `DisplayStudent.java` to view all records.
6. Run `UpdateStudent.java`, then verify the changed value.
7. Run `DeleteStudent.java`, then verify the removed row.
8. Run `MetadataDemo.java` to explain column metadata.
9. Run `CallableDemo.java` to demonstrate a stored procedure.
10. Run `StudentDB.java` to demonstrate the console mini-project.
11. Finally, launch `JDBCDashboard.java` for the graphical demonstration.

## ⚠️ Common Issues

### `No suitable driver found`

Ensure the MySQL connector JAR is included:

```powershell
$jar = Resolve-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"
java -cp "$jar;." <fully-qualified-class-name>
```

### `Wrong main class name`

Run package-qualified classes, not only their filenames:

```text
Day_5.JDBCPrograms.InsertStudent
Day_5.Day_5_miniProject.StudentDB
Day_5.Day_5_miniProject.JDBCDashboard
```

### Duplicate email error

The `email` column is unique. Use a different email for every insertion.

### Unknown table or column

Re-run `Day_5/Day_5_miniProject/schema.sql` to recreate the six-column `students` table.

## 📚 JDBC Concepts Demonstrated

- `DriverManager`
- `Connection`
- `Statement`
- `PreparedStatement`
- `CallableStatement`
- `ResultSet`
- `ResultSetMetaData`
- `try-with-resources`
- SQL exception handling
- CRUD operations

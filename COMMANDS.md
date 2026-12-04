# Terminal Commands

Run all commands from the project root:

> The `$jar` variable does not remain available in a newly opened terminal. Always run the setup block below first.

```powershell
cd "c:\Users\Student\OneDrive\Desktop\MF_KHAN\PROJECTS AND CODES\Day_5-"

$jar = Resolve-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"
```

Verify that both paths exist:

```powershell
Test-Path "Day_5\JDBCPrograms\DisplayStudent.java"
Test-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"
```

Both commands should return `True`.

## Compile All Java Programs

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\*.java" "Day_5\Day_5_miniProject\*.java"
```
----------------------------------------------------------


## Test Database Connection

**Operation:** Test MySQL connection

```powershell
java -cp "$jar;." Day_5.JDBCPrograms.JDBCConnection
```

## Insert Student

**Operation:** Insert a fixed student record into the database

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\InsertStudent.java"
java -cp "$jar;." Day_5.JDBCPrograms.InsertStudent
```

## Display Students

**Operation:** Display all student records

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\DisplayStudent.java"
java -cp "$jar;." Day_5.JDBCPrograms.DisplayStudent
```

## Update Student

**Operation:** Update a student record

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\UpdateStudent.java"
java -cp "$jar;." Day_5.JDBCPrograms.UpdateStudent
```

## Delete Student

**Operation:** Delete a student record

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\DeleteStudent.java"
java -cp "$jar;." Day_5.JDBCPrograms.DeleteStudent
```

## Show Table Metadata

**Operation:** Display column names and SQL types

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\MetadataDemo.java"
java -cp "$jar;." Day_5.JDBCPrograms.MetadataDemo
```

## Run Callable Procedure

**Operation:** Execute the MySQL stored procedure `getStudent`

```powershell
javac -cp "$jar" "Day_5\JDBCPrograms\CallableDemo.java"
java -cp "$jar;." Day_5.JDBCPrograms.CallableDemo
```

## Run Console Mini-Project

**Operation:** Open the menu-driven Student Management System

```powershell
javac -cp "$jar" `
  "Day_5\Day_5_miniProject\DBConnection.java" `
  "Day_5\Day_5_miniProject\StudentDB.java"

java -cp "$jar;." Day_5.Day_5_miniProject.StudentDB
```

## Run Swing Interface

**Operation:** Open the graphical JDBC dashboard

```powershell
javac -cp "$jar" `
  "Day_5\Day_5_miniProject\DBConnection.java" `
  "Day_5\Day_5_miniProject\JDBCDashboard.java"

java -cp "$jar;." Day_5.Day_5_miniProject.JDBCDashboard
```

## Run Everything in Sequence

**Operation:** Compile and execute all non-interactive programs

```powershell
$jar = Resolve-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"

javac -cp "$jar" "Day_5\JDBCPrograms\*.java"

java -cp "$jar;." Day_5.JDBCPrograms.JDBCConnection
java -cp "$jar;." Day_5.JDBCPrograms.InsertStudent
java -cp "$jar;." Day_5.JDBCPrograms.DisplayStudent
java -cp "$jar;." Day_5.JDBCPrograms.UpdateStudent
java -cp "$jar;." Day_5.JDBCPrograms.DeleteStudent
java -cp "$jar;." Day_5.JDBCPrograms.MetadataDemo
java -cp "$jar;." Day_5.JDBCPrograms.CallableDemo
```

## Database Verification Commands

### Open MySQL

```powershell
& "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -uroot -proot
```

### SQL Operations

```sql
USE studentdb;

-- View all records
SELECT * FROM students;

-- View table structure
DESCRIBE students;

-- Run callable procedure
CALL getStudent();
```

## Common Problem Commands

### Clean and Recompile

```powershell
Remove-Item -Recurse -Force bin -ErrorAction SilentlyContinue
javac -cp "$jar" -d bin "Day_5\JDBCPrograms\*.java" "Day_5\Day_5_miniProject\*.java"
java -cp "$jar;bin" Day_5.Day_5_miniProject.JDBCDashboard
```

### Check Java and Git

```powershell
java -version
javac -version
git --version
git status
```

## Troubleshooting: No Source Files

If `javac` shows `error: no source files`, re-run the setup block and verify the file exists:

```powershell
cd "c:\Users\Student\OneDrive\Desktop\MF_KHAN\PROJECTS AND CODES\Day_5-"
Test-Path "Day_5\JDBCPrograms\DisplayStudent.java"
$jar = Resolve-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"

javac -cp "$jar" "Day_5\JDBCPrograms\DisplayStudent.java"
java -cp "$jar;." Day_5.JDBCPrograms.DisplayStudent
```

## Troubleshooting: No Suitable JDBC Driver

If Java reports `No suitable driver found`, reset `$jar` before running the program:

```powershell
$jar = Resolve-Path "Day_5\JDBCPrograms\Lib\mysql-connector-j-26.10.0.jar"
java -cp "$jar;." Day_5.JDBCPrograms.DisplayStudent
```

Do not run `java` with only `;.` because the MySQL Connector/J JAR is then missing from the Java classpath.

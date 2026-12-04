-- Student Management System using JDBC (Day 5 Mini Project)
-- Run this script in MySQL Workbench before running StudentDB.java.
--
-- Note: This recreates the `students` table in `studentdb` with the
-- 6-column Mini Project schema (AUTO_INCREMENT id, UNIQUE email, course, marks).
-- If you want to keep the 4-column table from Practicals 1-6 untouched,
-- replace `studentdb` with `student_mgmt_db` below and in DBConnection.java.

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

-- Optional sample records to test View / Search / Update / Delete immediately
INSERT INTO students (name, email, age, course, marks) VALUES
('Rahul Sharma', 'rahul@gmail.com', 20, 'Computer Science', 88.5),
('Priya Verma', 'priya@gmail.com', 21, 'Information Technology', 92.0),
('Amit Patel', 'amit@gmail.com', 22, 'Data Science', 84.75);

SELECT * FROM students;

CREATE DATABASE studentdb;
USE studentdb;
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    rollno VARCHAR(50),
    course VARCHAR(50),
    marks INT
);

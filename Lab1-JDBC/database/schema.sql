CREATE DATABASE IF NOT EXISTS hanan_students_db;
USE hanan_students_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    first_name VARCHAR(60) NOT NULL,
    last_name VARCHAR(60) NOT NULL,
    grade DECIMAL(5,2) NOT NULL
);

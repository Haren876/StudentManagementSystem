
CREATE DATABASE IF NOT EXISTS student_management;

USE student_management;

CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    age INT CHECK (age >= 16),
    marks DECIMAL(5,2),
    dept_id INT,
    FOREIGN KEY (dept_id)
        REFERENCES departments(dept_id)
);

INSERT INTO departments (dept_name)
VALUES
('Computer Science'),
('Electronics'),
('Mechanical'),
('Information Technology');


INSERT INTO students
(name, email, age, marks, dept_id)
VALUES
('Charan', 'charan@gmail.com', 21, 85.5, 1),
('Srikar', 'srikar@gmail.com', 22, 91.0, 1),
('Santosh', 'santosh@gmail.com', 21, 78.5, 2),
('Sai', 'sai@gmail.com', 22, 88.0, 4),
('Karthik', 'karthik@gmail.com', 20, 95.0, 1);


SELECT s.student_id, s.name, s.email,
       s.marks, d.dept_name
FROM students s
JOIN departments d
ON s.dept_id = d.dept_id;

CREATE DATABASE IF NOT EXISTS library;
USE library;

CREATE TABLE IF NOT EXISTS login (
    userID VARCHAR(50) PRIMARY KEY,
    passsword VARCHAR(50)
);

-- Insert a default user
INSERT IGNORE INTO login (userID, passsword) VALUES ('admin', 'admin');

CREATE TABLE IF NOT EXISTS stud1 (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    course VARCHAR(100),
    branch VARCHAR(100),
    semester VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS book1 (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100),
    publisher VARCHAR(100),
    price VARCHAR(50),
    year VARCHAR(50),
    status VARCHAR(50),
    stud1id INT,
    issue VARCHAR(50),
    duedate VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS book_issue_log (
    id INT AUTO_INCREMENT PRIMARY KEY,
    book_id VARCHAR(50),
    book_name VARCHAR(100),
    publisher VARCHAR(100),
    price VARCHAR(50),
    year VARCHAR(50),
    issue_date VARCHAR(50),
    due_date VARCHAR(50),
    student_id INT,
    student_name VARCHAR(100),
    course VARCHAR(100),
    branch VARCHAR(100),
    semester VARCHAR(50),
    status VARCHAR(50),
    returned BOOLEAN DEFAULT FALSE
);

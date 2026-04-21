-- If Database Not Given then First, you need to create the database and table. Open your MySQL Workbench or Terminal and run these commands :

-- Create the database
CREATE DATABASE assignment_db; [cite: 801]

-- Use the database
USE assignment_db; [cite: 802]

-- Create the users table
CREATE TABLE users (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    email VARCHAR(100)
); [cite: 805, 810, 811]

-- Insert sample data
INSERT INTO users (id, name, email) VALUES
(1, 'Nikhil Tiwari', 'nikhil@example.com'), [cite: 815, 817]
(2, 'Altaf Shaikh', 'altaf@example.com'), [cite: 819]
(3, 'Gauri', 'gauri@example.com'); [cite: 821]


-- SQL Injection bypass (returns all users)
SELECT * FROM users WHERE id = 1 OR '1'='1';
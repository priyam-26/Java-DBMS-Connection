-- Create Datebase
CREATE DATABASE library_db;

-- Use the database
USE library_db;

-- Create Table
CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    price DOUBLE NOT NULL CHECK (price >= 0),
    UNIQUE (title, author)
);

-- Shows the schema/details of the books table
DESCRIBE books;
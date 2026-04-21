# 📚 Library Management System (Java + MySQL)

This is a simple **Library Management System** built using **Java (JDBC)** and **MySQL**.
It allows users to perform basic database operations like adding, viewing, updating, deleting, and searching books.

---

## 🚀 Features

- Add new books
- View all books
- Update book quantity
- Delete books
- Search books by title

---

## 🛠️ Technologies Used

- Java
- JDBC (Java Database Connectivity)
- MySQL

---

## 📂 Project Structure

```
├── Book.java
├── BookDAO.java
├── DBConnection.java
├── MainApp.java
├── library_db.sql
└── README.md
```

---

## 🗄️ Database Setup

1. Open MySQL
2. Run the SQL file:

```sql
SOURCE path_to/library_db.sql;
```

Or manually:

```sql
CREATE DATABASE library_db;
USE library_db;

CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    quantity INT NOT NULL CHECK (quantity >= 0),
    price DOUBLE NOT NULL CHECK (price >= 0),
    UNIQUE (title, author)
);
```

---

## 🔌 MySQL Connector (JAR Setup)

This project requires **MySQL Connector/J**.

### Step 1: Download JAR file

Download from:
https://dev.mysql.com/downloads/connector/j/

### Step 2: Add JAR to Project

#### If using VS Code / manual setup:

- Create a folder named `lib`
- Place the `.jar` file inside it

Example:

```
project-folder/
├── lib/
│   └── mysql-connector-j-8.x.x.jar
```

### Step 3: Add to Classpath

Compile:

```
javac -cp ".;lib/mysql-connector-j-8.x.x.jar" *.java
```

Run:

```
java -cp ".;lib/mysql-connector-j-8.x.x.jar" MainApp
```

_(Use `:` instead of `;` on Linux/Mac)_

---

## ⚙️ Database Configuration

Update credentials in `DBConnection.java` if needed:

```java
return DriverManager.getConnection(
    "jdbc:mysql://localhost:3307/library_db",
    "root",
    "CSE_Squad"
);
```

---

## ▶️ How to Run

1. Start MySQL server
2. Import database
3. Compile Java files
4. Run:

```
java MainApp
```

---

## 📌 Notes

- Ensure MySQL is running on port `3307` (or update in code)
- Do not forget to add the MySQL JAR file
- `.class` files are not included as they are auto-generated

---

## 👨‍💻 Author

Developed as a DBMS + Java project for academic submission.

---

## ⭐

If you find this project nice, you can give it a ⭐ on GitHub!

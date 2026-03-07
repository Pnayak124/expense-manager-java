# Expense Manager (Java)

A simple **Expense Manager application** built using **Java, JDBC, and MySQL**.
This project allows users to manage their daily expenses by adding, viewing, and deleting expense records stored in a database.

---

## Features

* Add new expense
* View all expenses
* Delete expense
* Store expense data in MySQL database
* Organized code using DAO pattern

---

## Tech Stack

* Java
* JDBC
* MySQL
* DAO Design Pattern

---

## Project Structure

```
ExpenseManager
 ├── src
 │   ├── main
 │   └── db
 ├── README.md
 └── .gitignore
```

---

## Database Setup

Create a database in MySQL.

```sql
CREATE DATABASE expense_manager;
```

Create a table for storing expenses.

```sql
CREATE TABLE expenses (
    id INT PRIMARY KEY AUTO_INCREMENT,
    paid_by VARCHAR(50),
    product VARCHAR(100),
    amount DOUBLE,
    expense_date DATE
);
```

---

## How to Run the Project

1. Clone the repository

```
git clone https://github.com/PawanNayak1916/expense-manager-java.git
```

2. Open the project in any Java IDE (IntelliJ IDEA / Eclipse / VS Code)

3. Configure database connection in the project

4. Run the main class

---

## Learning Objectives

This project helped in understanding:

* Java database connectivity (JDBC)
* CRUD operations
* DAO design pattern
* Database integration with Java
* Basic backend application structure

---

## Future Improvements

* Update expense feature
* Expense category support
* Monthly expense summary
* Web version using Spring Boot

---

## Author

Pawan Nayak

GitHub: https://github.com/PawanNayak1916

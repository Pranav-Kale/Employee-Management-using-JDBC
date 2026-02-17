# Employee Management JDBC

A simple Employee Management System built using Core Java and JDBC.

---

## 🚀 Features

- Insert Employee
- Update Employee Salary
- Delete Employee
- View All Employees
- View Employees By Department
- Get Maximum Salary
- Get Average Salary

---

## 🛠 Technologies Used

- Java
- JDBC
- MySQL

---

## 🗄 Database Setup

Run the following SQL script in MySQL before running the project:

```sql
CREATE DATABASE empdb;

USE empdb;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    dept VARCHAR(100),
    salary DOUBLE,
    joiningDt DATE
);

# Java Advanced Programming

Java projects from my Advanced Programming course at Universiti Utara Malaysia: a desktop payroll system with a MySQL database, plus two smaller exercises.

## 1. Payroll System (`payroll-system/`)

A Java Swing desktop app that calculates monthly salaries for car salesmen at a fictional company, Maju Auto Sales.

**Features**
- Add, search, update and delete salesman records (staff ID, name, IC, bank account, month and year, cars sold, total sales)
- Calculates salary automatically:
  - Basic salary of RM1,800
  - Car body commission (1% of total sales)
  - Incentive commission by number of cars sold (tiered)
  - Monthly income tax using progressive brackets
  - EPF (KWSP) deduction at 11%
  - Net salary
- Display all records in a table
- Generate a monthly sales report sorted by total sales (text file)
- Input validation with clear error messages

**Tech:** Java, Swing (NetBeans GUI builder), MySQL, JDBC

**Database tables:** `salesman_info` (staff details and sales) and `payroll_data` (body commission, incentive commission, gross salary, tax, EPF, net salary)

**Run it:** open `payroll-system` in NetBeans, create a MySQL database named `companypayrollschemas` with the two tables, update the login in `src/payroll/DB.java` if needed, then run `PayrollApp`.

## 2. Exercises (`exercises/`)

| Exercise | What it does |
|---|---|
| `product-management` | Console app to add, search, delete and list products using a `TreeMap` |
| `book-form` | Console app that saves book records to a text file and reads them back (file I/O) |

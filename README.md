# Restaurant Management System

## Overview

The Restaurant Management System is a Java-based, command-line application designed to manage the main operations of a restaurant.

The system allows users to manage customers, employees, menu items, ingredients, and orders through a terminal-based user interface. The application uses object-oriented programming principles and connects to a MariaDB database using JDBC.

The project was developed as a group project to demonstrate Java programming, object-oriented design, database integration, exception handling, and CRUD operations.

---

## Features

### Customer Management
- Add a new customer
- View a customer by ID
- View all customers
- Update customer information
- Delete a customer
- Manage loyalty points

### Employee Management
- Add employees by role
- Manage Managers
- Manage Staff
- Manage Delivery employees
- View employees
- Update employee information
- Delete employees

### Menu Management
- Add menu items
- View menu items
- View all menu items
- Update menu items
- Update item availability
- Delete menu items

### Order Management
- Create orders
- Select customers and employees
- Select available menu items
- Add multiple items to an order
- Calculate subtotal
- Apply discounts
- Calculate GST
- Add tips
- Calculate total amount
- Preview an order receipt
- View orders
- Update order payment status
- Delete orders and their associated order items

### Ingredient Management
- Add ingredients
- View ingredients
- View all ingredients
- Update ingredient information
- Add stock
- Use stock
- Delete ingredients

---

## Technologies Used

- **Java**
- **MariaDB**
- **JDBC**
- **Eclipse IDE**
- **Git / GitHub**

---

## Object-Oriented Programming Concepts

The project demonstrates several important object-oriented programming concepts.

### Classes

The system uses separate model classes to represent different entities, including:

- `Customer`
- `Employee`
- `Manager`
- `Staff`
- `Delivery`
- `MenuItems`
- `Ingredients`
- `Orders`
- `OrderItems`

### Inheritance

Employee types use inheritance to share common employee information.

```text
Employee
   |
   +---- Manager
   |
   +---- Staff
   |
   +---- Delivery
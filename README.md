# Inventory Management System

A Java-based Inventory Management System developed using Object-Oriented Programming (OOP), JDBC, and MySQL. This project helps manage product records through database operations.

## Features

- Add new products
- View all products
- Update product details
- Delete products
- Store product information in a MySQL database
- Handle duplicate product IDs
- Validate product inputs
- Connect Java application to MySQL using JDBC

## Technologies Used

- **Programming Language:** Java
- **IDE:** Eclipse
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Database Tool:** MySQL Workbench

## Project Structure

```text
Inventory-Management-System
│
├── src
│   └── Inventory
│       ├── Product.java
│       ├── ProductDAO.java
│       ├── DBConnection.java
│       └── InventoryManagementSystem.java
│
├── .classpath
└── .project
```

## Database Structure

**Database Name:** `inventory_db`

**Table Name:** `products`

| Column | Data Type | Description |
|---|---|---|
| pid | INT | Product ID (Primary Key) |
| name | VARCHAR(100) | Product Name |
| price | DOUBLE | Product Price |
| quantity | INT | Available Quantity |

## Setup and Execution

1. Install Java JDK and Eclipse IDE.
2. Install MySQL Server and MySQL Workbench.
3. Create a database named `inventory_db`.
4. Create the `products` table.
5. Download MySQL Connector/J.
6. Add the Connector/J JAR to the project's Build Path in Eclipse.
7. Configure your own MySQL username and password in `DBConnection.java`.
8. Run `InventoryManagementSystem.java`.

## CRUD Operations

The application supports all four CRUD operations:

- **Create:** Add products.
- **Read:** View product records.
- **Update:** Modify existing product details.
- **Delete:** Remove products.

## Learning Outcomes

- Understanding Object-Oriented Programming in Java.
- Working with MySQL databases.
- Implementing JDBC connectivity.
- Using PreparedStatement and ResultSet.
- Performing database CRUD operations.
- Handling SQL exceptions.

## Author

Developed as a Java project to practice Java, JDBC, and MySQL integration.

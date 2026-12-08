# StockWise – Smart Inventory and Asset Management System

StockWise is a console-based Smart Inventory and Asset Management System developed using Java and Object-Oriented Programming (OOP) principles.

The application is designed to simplify inventory operations by managing products, stock levels, stock movements, and inventory reports through a menu-driven interface.

This project demonstrates practical Java programming, object-oriented design, modular architecture, business logic implementation, Java Collections Framework, and input validation.

## Features

### 1. Product Management
- Add new products
- View all available products
- Search products by ID or name
- Update product details
- Delete products
- Prevent duplicate product IDs
- Validate product information

### 2. Inventory Management
- Track product quantities
- Manage stock levels
- View product availability
- Maintain minimum stock-level information
- Keep product information synchronized during updates and deletion

### 3. Stock In Management
- Add stock to existing products
- Update product quantities automatically
- Record successful stock-in transactions
- Maintain stock movement history

### 4. Stock Out Management
- Remove stock from existing products
- Update product quantities automatically
- Prevent stock-out operations when sufficient stock is unavailable
- Record successful stock-out transactions

### 5. Stock Movement History
- Record stock-in and stock-out transactions
- Maintain movement IDs
- Store product IDs, movement types, quantities, and date-time details
- View complete stock movement history
- View the latest stock movement

### 6. Low Stock Management
- Identify products whose quantities are at or below their minimum stock levels
- Display low-stock products
- Help identify products that may require restocking

### 7. Inventory Reports
- Calculate the total number of products
- Calculate total available stock quantity
- Calculate total inventory value
- View products grouped by category
- Generate inventory summaries

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Core Java | Application development |
| OOP | Object-oriented application design |
| Java Collections Framework | In-memory data management |
| ArrayList | Store and manage products |
| HashMap | Retrieve products using their IDs |
| LinkedList | Maintain stock movement history |
| HashSet and TreeSet | Manage unique categories |
| Iterator | Traverse and remove collection elements |
| Comparable | Define natural product sorting |
| Java Date-Time API | Store stock movement date and time |
| Maven | Project and dependency management |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control and project hosting |

## OOP and Java Concepts Implemented

This project demonstrates the following Java and object-oriented programming concepts:

- **Classes and Objects:** Represent products and stock movements.
- **Encapsulation:** Protect object data using private fields and controlled access through getters.
- **Constructors:** Initialize products and stock movement objects.
- **Abstraction:** Separate application responsibilities into model, repository, service, and utility layers.
- **Packages:** Organize the application into logical packages.
- **Collections Framework:** Manage inventory data using different collection types.
- **Generics:** Work with type-safe Java collections.
- **Comparable:** Define natural sorting based on product IDs.
- **equals() and hashCode():** Define product equality using product IDs.
- **Iterator:** Traverse collections and safely remove elements.
- **Optional:** Handle product lookup results.
- **Exception Handling:** Handle invalid operations and application errors.
- **Input Validation:** Prevent invalid product and stock operations.
- **Java Date-Time API:** Track stock movement timestamps.

## Project Architecture

StockWise follows a layered architecture by separating application execution, business logic, data management, and entity representation.

### Model Package

Contains classes representing the main application entities:

- Product
- StockMovement

### Repository Package

Contains the class responsible for inventory data management:

- InventoryRepository

It manages product records and stock movement history using Java Collections.

### Service Package

Contains classes responsible for business logic and operations:

- ProductService
- StockService
- ReportService

### Utility Package

Contains reusable input validation functionality:

- InputValidator

### Exception Package

Contains the custom application exception:

- StockWiseException

### Main Class

Contains Main.java, which provides the console-based menu and connects the different service classes.

## Project Structure

```text
StockWise/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── stockwise/
│   │               ├── Main.java
│   │               │
│   │               ├── model/
│   │               │   ├── Product.java
│   │               │   └── StockMovement.java
│   │               │
│   │               ├── repository/
│   │               │   └── InventoryRepository.java
│   │               │
│   │               ├── service/
│   │               │   ├── ProductService.java
│   │               │   ├── StockService.java
│   │               │   └── ReportService.java
│   │               │
│   │               ├── util/
│   │               │   └── InputValidator.java
│   │               │
│   │               └── exception/
│   │                   └── StockWiseException.java
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── stockwise/
│                   └── repository/
│                       └── InventoryRepositoryTest.java
│
├── StockWise screenshots/
│   ├── 01-main-menu-add-product.png
│   ├── 02-view-all-products.png
│   ├── 03-search-update-product.png
│   ├── 04-duplicate-product-validation.png
│   ├── 05-stock-in.png
│   ├── 06-stock-out.png
│   ├── 07-stock-movement-history.png
│   ├── 08-low-stock-products.png
│   ├── 09-inventory-reports.png
│   └── 10-delete-product.png
│
├── pom.xml
├── .gitignore
└── README.md
```

## Prerequisites

Before running StockWise, make sure you have:

- Java Development Kit (JDK 21) installed
- IntelliJ IDEA or another Java IDE
- Maven support
- Basic knowledge of running Java applications

## How to Run the Project

Clone the repository after it has been published on GitHub:

```bash
git clone https://github.com/rajtharun5/StockWise-Java.git
```

Open the project in IntelliJ IDEA.

Allow Maven to load and configure the project.

Make sure JDK 21 is selected as the project SDK.

Navigate to:

```text
src/main/java/com/stockwise/Main.java
```

Run the Main class.

Use the console menu to access the different inventory management operations.

## Input Validation

StockWise includes validation to improve data accuracy and prevent invalid operations.

- Positive product ID validation
- Duplicate product ID prevention
- Non-empty product name and category validation
- Non-negative product price validation
- Non-negative quantity and minimum stock validation
- Invalid numeric input handling
- Stock-in quantity validation
- Stock-out quantity validation
- Prevention of stock-out operations when available stock is insufficient
- Prevention of invalid stock movement records

## Screenshots

The following screenshots demonstrate the major features and operations of StockWise.

### 1. Main Menu and Add Product

![Main Menu and Add Product](<StockWise screenshots/01-main-menu-add-product.png>)

### 2. View All Products

![View All Products](<StockWise screenshots/02-view-all-products.png>)

### 3. Search and Update Product

![Search and Update Product](<StockWise screenshots/03-search-update-product.png>)

### 4. Duplicate Product Validation

![Duplicate Product Validation](<StockWise screenshots/04-duplicate-product-validation.png>)

### 5. Stock In

![Stock In](<StockWise screenshots/05-stock-in.png>)

### 6. Stock Out

![Stock Out](<StockWise screenshots/06-stock-out.png>)

### 7. Stock Movement History

![Stock Movement History](<StockWise screenshots/07-stock-movement-history.png>)

### 8. Low Stock Products

![Low Stock Products](<StockWise screenshots/08-low-stock-products.png>)

### 9. Inventory Reports

![Inventory Reports](<StockWise screenshots/09-inventory-reports.png>)

### 10. Delete Product

![Delete Product](<StockWise screenshots/10-delete-product.png>)

## Data Storage

StockWise currently uses the Java Collections Framework to store and manage inventory data in memory.

- ArrayList stores product records.
- HashMap provides product lookup using product IDs.
- LinkedList maintains stock movement history.
- HashSet and TreeSet manage unique product categories.

Data is maintained while the application is running and is lost when the application terminates.

Database integration and persistent storage can be introduced in future versions.

## Future Enhancements

- Integrate MySQL for permanent data storage
- Implement JDBC for database connectivity
- Develop REST APIs using Spring Boot
- Introduce a React-based user interface
- Implement user authentication and role-based access
- Add supplier and purchase order management
- Generate downloadable inventory reports
- Add automated testing and application deployment

## Learning Outcomes

Through this project, I gained practical experience in:

- Applying Java OOP concepts in a real-world-inspired application
- Using the Java Collections Framework for data management
- Understanding the differences between ArrayList, HashMap, LinkedList, HashSet, and TreeSet
- Designing layered Java applications
- Separating business logic from data management
- Implementing inventory and stock management workflows
- Handling exceptions and validating user input
- Maintaining stock movement history
- Generating inventory reports
- Testing repository operations

## Author

**RAMAVATH THARUN**

Aspiring Java Backend Developer | B.Tech Computer Science and Engineering

GitHub: [github.com/rajtharun5](https://github.com/rajtharun5)
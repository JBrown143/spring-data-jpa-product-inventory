# Spring Data JPA Product Inventory Manager

## Project Overview

A console-based product inventory application developed
using Java 21, Spring Boot, Spring Data JPA, Hibernate,
and an in-memory H2 database.

This project demonstrates object-relational mapping,
repository interfaces, CRUD operations, method-name
query derivation, and custom JPQL queries.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- IntelliJ IDEA

## Project Structure

    src/main/
        java/com/example/productinventory/
            entity/
                Product.java
            repository/
                ProductRepository.java
            runner/
                ProductRunner.java
            ProductinventoryApplication.java
        resources/
            application.properties

## Product Entity

The Product class represents a database entity
mapped to the products table.

It contains the following fields:

- id: Automatically generated primary key.
- name: Name of the product.
- category: Product category.
- price: Product price stored as BigDecimal.
- stockQuantity: Number of units in stock.

The entity uses JPA annotations including @Entity,
@Table, @Id, @GeneratedValue, and @Column.

## Product Repository

ProductRepository extends JpaRepository<Product, Long>.

Spring Data JPA automatically generates the repository
implementation and provides built-in CRUD operations.

## Derived Query Methods

### 1. findByCategory(String category)

Retrieves all products belonging to a specified
category.

Searching for Electronics returns three products:
Laptop, Mouse, and Keyboard.

### 2. findByPriceLessThan(BigDecimal price)

Retrieves all products whose price is strictly
less than the specified amount.

Searching for products under $50 returns six
products from the sample inventory.

### 3. findByStockQuantity(int stockQuantity)

Retrieves products with a specified stock quantity.

Passing zero returns all out-of-stock products:
Keyboard, Hoodie, and Toaster.

## Custom JPQL Query

### 4. findAveragePriceByCategory()

Uses the @Query annotation to calculate the
average product price within each category.

    SELECT p.category, AVG(p.price)
    FROM Product p
    GROUP BY p.category
    ORDER BY p.category

The GROUP BY clause groups products by category.
The AVG function calculates the average price
of the products within each group.

The query returns a List<Object[]> containing
the category name and its average price.

## Verified Query Results

| Query | Result |
|---|---|
| All products | 8 products |
| Electronics | 3 products |
| Products under $50 | 6 products |
| Out-of-stock products | 3 products |

### Average Price by Category

| Category | Average Price |
|---|---:|
| Appliances | $54.99 |
| Clothing | $36.66 |
| Electronics | $324.99 |

## CRUD Operations

The application demonstrates the following
inherited repository methods:

- save(): Creates or updates a product.
- saveAll(): Saves multiple products.
- findAll(): Retrieves all products.
- findById(): Retrieves a product by ID.
- deleteById(): Deletes a product.
- existsById(): Checks whether a product exists.
- count(): Counts the database records.

A temporary Desk Lamp product is created,
retrieved, updated, and deleted to demonstrate
all four CRUD operations.

After the demonstration, the original eight
products remain in the database.

## CommandLineRunner

The ProductRunner class implements CommandLineRunner.

It automatically executes after Spring Boot
initializes, inserts eight sample products,
calls each repository query, demonstrates CRUD
operations, and prints the results to the console.

## How to Run

1. Open the project in IntelliJ IDEA.
2. Ensure Java 21 is installed.
3. Allow Maven to resolve the dependencies.
4. Open the terminal.
5. Execute the following command:

       .\mvnw.cmd spring-boot:run

6. Review the database query results.

## Database Configuration

The application uses an in-memory H2 database
named productdb.

Hibernate creates the database table when the
application starts and drops it at shutdown.

The sample inventory is recreated each time
the application runs.

## Concepts Demonstrated

- Object-relational mapping (ORM)
- JPA entity annotations
- Primary key generation
- Repository interfaces
- Java generics
- Method-name query derivation
- Custom JPQL queries
- Aggregate functions
- Constructor dependency injection
- CRUD operations
- CommandLineRunner

## Future Improvements

- Integrate PostgreSQL or MySQL.
- Implement a service layer.
- Create a REST API.
- Add product validation.
- Add automated repository tests.
- Deploy the application to AWS.
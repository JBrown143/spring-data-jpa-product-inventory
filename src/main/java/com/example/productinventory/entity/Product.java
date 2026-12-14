package com.example.productinventory.entity;

// Import the JPA annotations needed to map
// our Java class to a database table.
import jakarta.persistence.*;

// BigDecimal allows us to store monetary
// values without floating-point inaccuracies.
import java.math.BigDecimal;

// Tells JPA that this class represents
// an entity stored in a database.
@Entity

// Specifies the name of the database table.
@Table(name = "products")
public class Product {

    // =====================================
    // FIELDS
    // =====================================

    // Identifies this field as the primary key.
    @Id

    // The database automatically generates
    // a unique ID for each new product.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The product name cannot be null.
    @Column(nullable = false)
    private String name;

    // The product category cannot be null.
    @Column(nullable = false)
    private String category;

    // Store prices with two decimal places.
    // Precision 10 means up to 10 total digits.
    // Scale 2 means 2 digits after the decimal.
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Stores the number of products in stock.
    @Column(nullable = false)
    private int stockQuantity;

    // =====================================
    // CONSTRUCTORS
    // =====================================

    // JPA requires a no-argument constructor
    // so it can create Product objects when
    // retrieving information from the database.
    public Product() {
    }

    // This constructor allows us to create
    // products with their initial information.
    // We don't include the ID because the
    // database generates it automatically.
    public Product(String name,
                   String category,
                   BigDecimal price,
                   int stockQuantity) {

        this.name = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // =====================================
    // GETTERS AND SETTERS
    // =====================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    // =====================================
    // TOSTRING METHOD
    // =====================================

    // Provides a readable representation of
    // a Product when we print it to the console.
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=$" + price +
                ", stockQuantity=" + stockQuantity +
                '}';
    }
}
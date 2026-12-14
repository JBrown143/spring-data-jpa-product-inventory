package com.example.productinventory.runner;

// Import our entity and repository.
import com.example.productinventory.entity.Product;
import com.example.productinventory.repository.ProductRepository;

// CommandLineRunner executes code after Spring Boot starts.
import org.springframework.boot.CommandLineRunner;

// Registers this class as a Spring-managed component.
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

// Spring automatically discovers this class.
@Component
public class ProductRunner implements CommandLineRunner {

    // Gives this class access to our repository methods.
    private final ProductRepository productRepository;

    // Constructor dependency injection.
    // Spring automatically supplies the repository.
    public ProductRunner(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Spring Boot automatically calls this method
    // after the application has initialized.
    @Override
    public void run(String... args) {

        // =========================================
        // STEP 1: CREATE EIGHT SAMPLE PRODUCTS
        // =========================================

        List<Product> products = List.of(

                new Product(
                        "Laptop",
                        "Electronics",
                        new BigDecimal("899.99"),
                        12
                ),

                new Product(
                        "Mouse",
                        "Electronics",
                        new BigDecimal("24.99"),
                        30
                ),

                new Product(
                        "Keyboard",
                        "Electronics",
                        new BigDecimal("49.99"),
                        0
                ),

                new Product(
                        "T-Shirt",
                        "Clothing",
                        new BigDecimal("19.99"),
                        25
                ),

                new Product(
                        "Jeans",
                        "Clothing",
                        new BigDecimal("49.99"),
                        15
                ),

                new Product(
                        "Hoodie",
                        "Clothing",
                        new BigDecimal("39.99"),
                        0
                ),

                new Product(
                        "Coffee Maker",
                        "Appliances",
                        new BigDecimal("79.99"),
                        8
                ),

                new Product(
                        "Toaster",
                        "Appliances",
                        new BigDecimal("29.99"),
                        0
                )
        );

        // Save all eight products to the H2 database.
        productRepository.saveAll(products);

        System.out.println("\n====================================");
        System.out.println("PRODUCT INVENTORY MANAGER");
        System.out.println("====================================");

        System.out.println("Total products saved: "
                + productRepository.count());


        // =========================================
        // STEP 2: DISPLAY ALL PRODUCTS
        // =========================================

        System.out.println("\n--- ALL PRODUCTS ---");

        List<Product> allProducts =
                productRepository.findAll();

        for (Product product : allProducts) {
            System.out.println(product);
        }


        // =========================================
        // QUERY 1: FIND PRODUCTS BY CATEGORY
        // =========================================

        System.out.println("\n--- ELECTRONICS PRODUCTS ---");

        List<Product> electronics =
                productRepository.findByCategory("Electronics");

        for (Product product : electronics) {
            System.out.println(product);
        }


        // =========================================
        // QUERY 2: FIND PRODUCTS UNDER $50
        // =========================================

        System.out.println("\n--- PRODUCTS UNDER $50 ---");

        List<Product> affordableProducts =
                productRepository.findByPriceLessThan(
                        new BigDecimal("50.00")
                );

        for (Product product : affordableProducts) {
            System.out.println(product);
        }


        // =========================================
        // QUERY 3: FIND OUT-OF-STOCK PRODUCTS
        // =========================================

        System.out.println("\n--- OUT-OF-STOCK PRODUCTS ---");

        List<Product> outOfStockProducts =
                productRepository.findByStockQuantity(0);

        for (Product product : outOfStockProducts) {
            System.out.println(product);
        }


        // =========================================
        // QUERY 4: AVERAGE PRICE PER CATEGORY
        // =========================================

        System.out.println("\n--- AVERAGE PRICE BY CATEGORY ---");

        List<Object[]> averages =
                productRepository.findAveragePriceByCategory();

        // Each Object array contains two values:
        // row[0] = category name
        // row[1] = average price

        for (Object[] row : averages) {

            String category = (String) row[0];

            Double averagePrice = (Double) row[1];

            // %.2f displays a number with two decimal places.
            // %n moves to the next line.
            System.out.printf(
                    "%s: $%.2f%n",
                    category,
                    averagePrice
            );
        }


        // =========================================
        // STEP 3: DEMONSTRATE CRUD OPERATIONS
        // =========================================

        System.out.println("\n--- CRUD DEMONSTRATION ---");

        // CREATE: Save a new temporary product.
        Product newProduct = new Product(
                "Desk Lamp",
                "Home",
                new BigDecimal("34.99"),
                10
        );

        newProduct = productRepository.save(newProduct);

        System.out.println("Created: " + newProduct);

        Long productId = newProduct.getId();


        // READ: Retrieve the product by its ID.
        Product retrievedProduct =
                productRepository.findById(productId)
                        .orElseThrow();

        System.out.println("Retrieved: " + retrievedProduct);


        // UPDATE: Change the stock quantity.
        retrievedProduct.setStockQuantity(20);

        Product updatedProduct =
                productRepository.save(retrievedProduct);

        System.out.println("Updated: " + updatedProduct);


        // DELETE: Remove the temporary product.
        productRepository.deleteById(productId);

        System.out.println("Product deleted successfully.");

        // Verify that the product no longer exists.
        System.out.println("Product still exists: "
                + productRepository.existsById(productId));

        System.out.println("Final product count: "
                + productRepository.count());


        // =========================================
        // END OF APPLICATION
        // =========================================

        System.out.println("\n====================================");
        System.out.println("ALL OPERATIONS COMPLETED");
        System.out.println("====================================");
    }
}
package com.example.productinventory.repository;

import com.example.productinventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

// Inherits built-in CRUD operations from JpaRepository.
public interface ProductRepository
        extends JpaRepository<Product, Long> {

    // Query 1: Find products in a specific category.
    List<Product> findByCategory(String category);

    // Query 2: Find products below a specified price.
    List<Product> findByPriceLessThan(BigDecimal price);

    // Query 3: Find products with a specified stock quantity.
    // Passing 0 returns out-of-stock products.
    List<Product> findByStockQuantity(int stockQuantity);

    // Query 4: Custom JPQL query that calculates
    // the average product price for each category.
    @Query("SELECT p.category, AVG(p.price) " +
            "FROM Product p GROUP BY p.category " +
            "ORDER BY p.category")
    List<Object[]> findAveragePriceByCategory();

}
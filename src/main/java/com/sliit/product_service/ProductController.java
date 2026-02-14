package com.sliit.product_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // 1. POST - Create a new product 
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    // 2. GET - Retrieve all products 
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 3. GET by ID - Retrieve a specific product 
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        // This finds the product by ID or returns null if not found
        return productRepository.findById(id).orElse(null);
    }

    // 4. DELETE - Remove a product by ID 
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductManagementController {

    // 1. GET - Display all products
    @GetMapping("/products")
    public String getAllProducts() {
        return "Displaying all products";
    }

    // 2. GET - Search product by ID
    @GetMapping("/products/{id}")
    public String getProductById(@PathVariable int id) {
        return "Product ID: " + id;
    }

    // 3. POST - Add a new product
    @PostMapping("/products")
    public String addProduct(@RequestBody Product product) {
        return "Product added successfully: " + product;
    }

    // 4. PUT - Update product details
    @PutMapping("/products/{id}")
    public String updateProduct(
            @PathVariable int id,
            @RequestBody Product product) {

        return "Product ID: " + id +
               " updated successfully: " + product;
    }

    // 5. DELETE - Delete product
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product ID: " + id + " deleted successfully";
    }
}

// Product class
class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product ID: " + productId +
               ", Product Name: " + productName +
               ", Category: " + category +
               ", Price: " + price;
    }
}


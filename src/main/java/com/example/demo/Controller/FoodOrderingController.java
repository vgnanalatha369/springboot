package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodOrderingController {

    // 1. GET - Display all food items
    @GetMapping("/foods")
    public String getAllFoods() {
        return "Displaying all food items";
    }

    // 2. GET - Search food by ID
    @GetMapping("/foods/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Food ID: " + id;
    }

    // 3. GET - Search food by category
    @GetMapping("/foods/category")
    public String getFoodByCategory(@RequestParam String category) {
        return "Food Category: " + category;
    }

    // 4. POST - Add a food item
    @PostMapping("/foods")
    public String addFood(@RequestBody Food food) {
        return "Food added successfully: " + food;
    }

    // 5. PUT - Update food details
    @PutMapping("/foods/{id}")
    public String updateFood(
            @PathVariable int id,
            @RequestBody Food food) {

        return "Food ID: " + id +
               " updated successfully: " + food;
    }

    // 6. DELETE - Delete food item
    @DeleteMapping("/foods/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food ID: " + id + " deleted successfully";
    }
}

// Food class
class Food {

    private int foodId;
    private String foodName;
    private String category;
    private double price;

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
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
        return "Food ID: " + foodId +
               ", Food Name: " + foodName +
               ", Category: " + category +
               ", Price: " + price;
    }
}

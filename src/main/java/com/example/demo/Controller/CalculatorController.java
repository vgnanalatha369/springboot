package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @GetMapping("/calculator/add")
    public String add(
            @RequestParam int a,
            @RequestParam int b) {

        int sum = a + b;

        return "Sum: " + sum;
    }

    @GetMapping("/calculator/multiply")
    public String multiply(
            @RequestParam int a,
            @RequestParam int b) {

        int product = a * b;

        return "Product: " + product;
    }
}


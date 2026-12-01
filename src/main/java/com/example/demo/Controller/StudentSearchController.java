package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentSearchController {

    @GetMapping("/student/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }
}


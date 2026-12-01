package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student Details: Name: Gnana Latha V, Roll No: 101, Department: CSE-AI";
    }

    @GetMapping("/student/name")
    public String studentName() {
        return "Gnana Latha V";
    }

    @GetMapping("/student/department")
    public String department() {
        return "Computer Science and Engineering - Artificial Intelligence";
    }
}

package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentManagementController {

    // 1. GET - Display all students
    @GetMapping("/students")
    public String getAllStudents() {
        return "Displaying all students";
    }

    // 2. GET - Display student by ID
    @GetMapping("/students/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }

    // 3. POST - Add a new student
    @PostMapping("/students")
    public String addStudent(@RequestBody String student) {
        return "Student added successfully: " + student;
    }

    // 4. PUT - Update student information
    @PutMapping("/students/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody String student) {

        return "Student ID: " + id +
               " updated successfully. Details: " + student;
    }

    // 5. DELETE - Delete student by ID
    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student ID: " + id + " deleted successfully";
    }
}


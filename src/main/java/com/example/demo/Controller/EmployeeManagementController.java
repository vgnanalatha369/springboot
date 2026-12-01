package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeManagementController {

    // 1. GET - Display all employees
    @GetMapping("/employees")
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    // 2. GET - Retrieve employee by ID
    @GetMapping("/employees/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee ID: " + id;
    }

    // 3. POST - Add employee details
    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {
        return "Employee added successfully: " + employee;
    }

    // 4. PUT - Update employee salary
    @PutMapping("/employees/{id}")
    public String updateSalary(
            @PathVariable int id,
            @RequestBody double salary) {

        return "Employee ID: " + id +
               " salary updated successfully to: " + salary;
    }

    // 5. DELETE - Remove employee details
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee ID: " + id + " deleted successfully";
    }
}

// Employee class
class Employee {

    private int employeeId;
    private String employeeName;
    private String department;
    private double salary;

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee ID: " + employeeId +
               ", Employee Name: " + employeeName +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

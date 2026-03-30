package com.akshay.appraisalsystem.controller;

import com.akshay.appraisalsystem.entity.Employee;
import com.akshay.appraisalsystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Create
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee)
    {
        return  employeeService.saveEmployee(employee);
    }

    //Get All
    @GetMapping
    public List<Employee> getAllEmployees()
    {
        return employeeService.getAllEmployees();
    }

    // Get By ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id)
    {
        return employeeService.getEmployeeById(id).orElse(null);
    }

    // Update
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,@RequestBody Employee employee)
    {
        return employeeService.updateEmployee(id,employee);
    }

    // Delete
    @DeleteMapping("/{id}")
    public String  deleteEmployee(@PathVariable Long id)
    {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully!";
    }
}

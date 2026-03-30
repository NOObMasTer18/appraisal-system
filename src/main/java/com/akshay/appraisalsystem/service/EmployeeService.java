package com.akshay.appraisalsystem.service;

import com.akshay.appraisalsystem.entity.Employee;
import com.akshay.appraisalsystem.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface EmployeeService {

    public Employee saveEmployee(Employee employee);

    public List<Employee> getAllEmployees();

    public Optional<Employee> getEmployeeById(Long id);

    public  Employee updateEmployee(Long id,Employee employee);

    public void deleteEmployee(Long id);
}

package com.akshay.appraisalsystem.service.Impl;

import com.akshay.appraisalsystem.entity.Employee;
import com.akshay.appraisalsystem.repository.EmployeeRepository;
import com.akshay.appraisalsystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }


    @Override
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee existing = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));

        if (updatedEmployee.getName() != null)
            existing.setName(updatedEmployee.getName());

        if (updatedEmployee.getEmail() != null)
            existing.setEmail(updatedEmployee.getEmail());

        if (updatedEmployee.getDepartment() != null)
            existing.setDepartment(updatedEmployee.getDepartment());

        if (updatedEmployee.getRole() != null)
            existing.setRole(updatedEmployee.getRole());

        return employeeRepository.save(existing);
        }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}

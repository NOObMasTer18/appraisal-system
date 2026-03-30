package com.akshay.appraisalsystem.repository;

import com.akshay.appraisalsystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}

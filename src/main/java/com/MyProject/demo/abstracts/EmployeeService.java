package com.MyProject.demo.abstracts;

import com.MyProject.demo.entities.Employee;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.ArrayList;
import java.util.UUID;

public interface EmployeeService {
    Employee  findEmployeeById(UUID employeeId);
    ArrayList<Employee> getAllEmployees();
    ResponseEntity<@NotNull Employee> createEmployee(Employee employee);
    Employee updateEmployee(UUID employeeId, Employee employee);
    void deleteEmployee(UUID employeeId);
}

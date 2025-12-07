package com.MyProject.demo.Services;

import com.MyProject.demo.abstracts.EmployeeService;
import com.MyProject.demo.entities.Employee;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.UUID;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    ArrayList<Employee> employees = new ArrayList<>();

    public Employee findEmployeeById(UUID employeeId) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(employeeId))
                .findFirst()
                .orElse(null);
    }

    public ArrayList<Employee> getAllEmployees() {
        return employees;
    }

    public ResponseEntity<@NotNull Employee> createEmployee(Employee employee) {
        employee.setId(UUID.randomUUID());
        employee.setDepartmentId(UUID.randomUUID());
        employees.add(employee);
        return new ResponseEntity<@NotNull Employee> (employee, HttpStatus.CREATED);
    }


    public Employee updateEmployee(UUID employeeId, Employee employee) {
        employees.stream()
                .filter(e -> e.getId().equals(employee.getId()))
                .findFirst()
                .ifPresent(e -> {
                    e.setId(employee.getId());
                    e.setDepartmentId(employee.getDepartmentId());
                    e.setFirstName(employee.getFirstName());
                    e.setLastName(employee.getLastName());
                    e.setSalary(employee.getSalary());
                    e.setDepartmentId(employee.getDepartmentId());
                });
        return employee;
    }


    public void deleteEmployee(UUID employeeId) {
        employees.removeIf(employee -> employee.getId().equals(employeeId));
    }
}

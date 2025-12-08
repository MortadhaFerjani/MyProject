package com.MyProject.demo.Controller;

import com.MyProject.demo.abstracts.EmployeeService;
import com.MyProject.demo.entities.Employee;
import jakarta.validation.Valid;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    ArrayList<Employee> employees = new ArrayList<>();
    @Autowired
    private EmployeeService employeeService;

    /// Request all employees ///
    @GetMapping
    public ArrayList<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    /////////////////////////////////


    /// Request employee by ID///
    @GetMapping("/{employeeId}")
    public Employee getEmployeeById(@PathVariable UUID employeeId) {
        return employeeService.findEmployeeById(employeeId);
    }
    /////////////////////////////////

    /// Create new employee///
    @PostMapping
    public ResponseEntity<@NotNull Employee> createEmployee(@RequestBody @Valid Employee employee) {
        employeeService.createEmployee(employee);
        return new ResponseEntity<@NotNull Employee> (employee, HttpStatus.CREATED);
    }
    /////////////////////////////////

    /// Update employee///
    @PutMapping("/{employeeId}")
    public ResponseEntity<@NotNull Employee> updateEmployee(@PathVariable UUID employeeId, @RequestBody @Valid Employee employee) {
        Employee updatedEmployee = employeeService.updateEmployee(employeeId, employee);
        return new ResponseEntity<@NotNull Employee> (updatedEmployee, HttpStatus.OK);
    }
    /////////////////////////////////

    /// Delete an employee///
    @DeleteMapping("/{employeeId}")
    public  ResponseEntity<@NotNull String> deleteEmployee(@PathVariable UUID employeeId) {
        employeeService.deleteEmployee(employeeId);
        return new ResponseEntity<@NotNull String>("Employee deleted successfully", HttpStatus.OK);
    }
    /////////////////////////////////

}

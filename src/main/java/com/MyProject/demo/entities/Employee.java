package com.MyProject.demo.entities;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class Employee  {
    private UUID id;
    @NotNull(message = "First name is required")
    @NotEmpty(message = "First name is required")

    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate hireDate;
    private double salary;
    private String position;
    private UUID departmentId;
}

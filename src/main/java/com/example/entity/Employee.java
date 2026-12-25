package com.example.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Employee name is required")
    @Pattern(
            regexp = "^[a-zA-Z ]+$",
            message = "Name must contain only letters and spaces"
    )
    private String name;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than zero")
    private Long salary;

    @NotBlank(message = "Department is required")
    @Pattern(
            regexp = "^[a-zA-Z ]+$",
            message = "Department must contain only letters and spaces"
    )
    private String dept;
}
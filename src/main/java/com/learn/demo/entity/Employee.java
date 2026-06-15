package com.learn.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private Integer employeeId;

    @Column(name = "Emp_name", nullable = false, length = 50)
    private String employeeName;

    @Column(name = "department", length = 30)
    private String department;

    @Column(name = "email", length = 50, unique = true)
    private String email;

    @Column(name = "salary")
    private Double salary;
}
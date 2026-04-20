package com.example.employee_crud.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String name;
    private String email;
    private String department;
    public Employee(Long id, String name, String email, String department) {
        Id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }

    
    
}

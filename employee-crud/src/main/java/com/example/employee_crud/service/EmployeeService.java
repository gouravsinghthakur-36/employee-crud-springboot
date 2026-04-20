package com.example.employee_crud.service;

import java.util.List;

import com.example.employee_crud.entity.Employee;

public interface EmployeeService {

    List <Employee> getAllEmployee();
    Employee getEmployeeById(Long id);
    Employee saveEmployee(Employee employee);
    Employee updateEmployee(Long id, Employee employee);
    void deleteEmployee(Long id);

} 

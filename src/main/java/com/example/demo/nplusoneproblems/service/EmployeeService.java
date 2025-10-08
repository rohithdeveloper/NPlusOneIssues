package com.example.demo.nplusoneproblems.service;

import com.example.demo.nplusoneproblems.model.Employee;

import java.util.List;

public interface EmployeeService {

    // This method will demonstrate N+1 problem when accessing department info
    List<Employee> getAllEmployeesWithNPlusOneProblem();

    // This method solves N+1 problem using JOIN FETCH
    List<Employee> getAllEmployeesWithNPlusOneProblemFixed();

    Employee createEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> saveEmployees(List<Employee> employees);
}

package com.example.demo.nplusoneproblems.controller;

import com.example.demo.nplusoneproblems.model.Employee;
import com.example.demo.nplusoneproblems.serviceimpl.EmployeeServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeServiceImpl employeeService;

    public EmployeeController(EmployeeServiceImpl employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/create")
    public Employee createEmployee(@RequestBody  Employee employee) {
        Employee emp=employeeService.createEmployee(employee);
        return emp;
    }

    @PostMapping("/save")
    public List<Employee> saveEmployee(@RequestBody List<Employee> employees) {
        return employeeService.saveEmployees(employees);
    }

    @GetMapping("/all/nplusone")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployeesWithNPlusOneProblem();
    }

    @GetMapping("/all/nplusone/fixed")
    public List<Employee> getAllEmployeesFixed() {
        return employeeService.getAllEmployeesWithNPlusOneProblemFixed();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }
}

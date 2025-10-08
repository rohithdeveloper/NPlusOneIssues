package com.example.demo.nplusoneproblems.serviceimpl;

import com.example.demo.nplusoneproblems.model.Employee;
import com.example.demo.nplusoneproblems.repository.NPlusOne;
import com.example.demo.nplusoneproblems.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final NPlusOne nPlusOneRepository;

    public EmployeeServiceImpl(NPlusOne nPlusOneRepository) {
        this.nPlusOneRepository = nPlusOneRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        if(employee.getAddresses() != null) {
            employee.getAddresses().forEach(address -> address.setEmployee(employee));
        }
        return nPlusOneRepository.save(employee);
    }

    @Override
    public List<Employee> saveEmployees(List<Employee> employees) {
        for(Employee employee:employees){
            if(employee.getAddresses() != null) {
                employee.getAddresses().forEach(address -> address.setEmployee(employee));
            }
        }
        return nPlusOneRepository.saveAll(employees);
    }

    @Override
    public List<Employee> getAllEmployeesWithNPlusOneProblem() {
        // This will cause N+1 problem when accessing addresses
        List<Employee> employees = nPlusOneRepository.findAll();
        employees.forEach(employee -> employee.getAddresses().size());
        return employees;
    }
    @Override
    public List<Employee> getAllEmployeesWithNPlusOneProblemFixed() {
        // This will solve N+1 problem using JOIN FETCH
        List<Employee> employees = nPlusOneRepository.findAllEmployeesWithAddresses();
        return employees;
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return nPlusOneRepository.findById(id).orElse(null);
    }

}

package com.example.demo.nplusoneproblems.repository;

import com.example.demo.nplusoneproblems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NPlusOne extends JpaRepository <Employee, Long> {

    // before using this query for fetching employees, it will cause N+1 problem when accessing addresses
    // after using this query for fetching employees, it will solve N+1 problem using JOIN FETCH
    // it took 119ms to fetch 100 employees with addresses now it took 19ms to fetch 100 employees with addresses
    @Query("SELECT DISTINCT e FROM Employee e LEFT JOIN FETCH e.addresses")
    List<Employee> findAllEmployeesWithAddresses();
}

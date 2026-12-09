package com.example.mvc.repository;

import com.example.mvc.model.Employee;

import java.util.List;

public interface EmployeeRepository {
    List<Employee> findAll();

    void save(Employee employee);

    void delete(Integer id);

    Employee findById(Integer id);
}

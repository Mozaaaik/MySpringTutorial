package com.mozaaaik.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mozaaaik.entity.Employee;
import com.mozaaaik.entity.UpdateEmployeeRequest;
import com.mozaaaik.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired // Spring containerdan oluşan beanlerden gelir
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.getAllEmployees();
    }

    public Employee getEmployeeById(String id) {
        return employeeRepository.getEmployeeById(id);
    }

    public List<Employee> getEmployeeByParams(String firstName, String lastName) {
        return employeeRepository.getEmployeeByParams(firstName, lastName);
    }

    public Employee createEmployee(Employee newEmployee) {
        return employeeRepository.createEmployee(newEmployee);
    }

    public boolean deleteEmployee(String id) {
        return employeeRepository.deleteEmployee(id);
    }

    public Employee updateEmployee(String id, UpdateEmployeeRequest requestEmployee) {
        return employeeRepository.updateEmployee(id, requestEmployee);
    }
}

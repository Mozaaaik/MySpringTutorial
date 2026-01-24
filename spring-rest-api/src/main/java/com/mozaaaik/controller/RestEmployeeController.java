package com.mozaaaik.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mozaaaik.entity.Employee;
import com.mozaaaik.services.EmployeeService;

@RestController
@RequestMapping("/rest/api")
public class RestEmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees/list")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

}

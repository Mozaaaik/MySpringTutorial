package com.mozaaaik.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mozaaaik.entity.Employee;
import com.mozaaaik.entity.UpdateEmployeeRequest;
import com.mozaaaik.services.EmployeeService;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/rest/api")
public class RestEmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/employees/list")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable String id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/employees/list-with-params") // http://localhost:8080/rest/api/employees?firstName=Furkan&lastName=Elidolu
    // Query Parametreleri
    public List<Employee> getEmployeeByParams(
            @RequestParam String firstName,
            @RequestParam String lastName) {

        System.out.println("firstName: " + firstName);
        System.out.println("lastName: " + lastName);
        return employeeService.getEmployeeByParams(firstName, lastName);
    }

    @PostMapping("/employees/create")
    public Employee createEmployee(@RequestBody Employee newEmployee) {
        return employeeService.createEmployee(newEmployee);
    }

    @DeleteMapping("employees/delete/{id}")
    public boolean deleteEmployee(@PathVariable String id) {
        return employeeService.deleteEmployee(id);
    }

    @PutMapping("employees/update/{id}")
    public Employee updateEmployee(
            @PathVariable String id,
            @RequestBody UpdateEmployeeRequest requestEmployee) {

        System.out.println(requestEmployee);
        return employeeService.updateEmployee(id, requestEmployee);
    }

}

// Contoller -> Service -> Repository
// Service sınıfında kontroller yapılır repositoryde veritabanı işlemlerini
// yapar fonksiyonlar yazılır
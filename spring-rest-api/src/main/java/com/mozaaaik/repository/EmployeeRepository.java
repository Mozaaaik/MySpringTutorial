package com.mozaaaik.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mozaaaik.entity.Employee;
import com.mozaaaik.entity.UpdateEmployeeRequest;

@Repository
public class EmployeeRepository {

    @Autowired
    private List<Employee> employeeList;

    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    public Employee getEmployeeById(String id) {

        Employee findEmployee = null;

        for (Employee employee : employeeList) {

            if (id.equals(employee.getId())) {
                findEmployee = employee;
                break;
            }
        }

        return findEmployee;
    }

    public List<Employee> getEmployeeByParams(String firstName, String lastName) {

        List<Employee> employeeWithParams = new ArrayList<>();

        if (firstName == null && lastName == null) {
            return employeeList;
        }

        for (Employee employee : employeeList) {

            if (employee.getFirstName().equalsIgnoreCase(firstName)
                    && employee.getLastName().equalsIgnoreCase(lastName)) {
                employeeWithParams.add(employee);
            }
        }

        return employeeWithParams;
    }

    public Employee createEmployee(Employee newEmployee) {
        employeeList.add(newEmployee);
        return newEmployee;
    }

    public boolean deleteEmployee(String id) {
        if (id == null) {
            return false;
        }
        return employeeList.removeIf(employee -> employee.getId().equals(id));
    }

    public Employee updateEmployee(String id, UpdateEmployeeRequest request) {
        return employeeList.stream() // Listeyi bir "akış bandına" dönüştürür. Artık elemanlar tek tek işlenmek üzere
                                     // sıraya girer.
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .map(employee -> {
                    employee.setFirstName(request.getFirstName());
                    employee.setLastName(request.getLastName());
                    return employee;
                })
                .orElse(null);
    }

}

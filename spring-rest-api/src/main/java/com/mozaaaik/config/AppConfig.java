package com.mozaaaik.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mozaaaik.entity.Employee;

@Configuration
public class AppConfig {

    // Bu metodu uygulama başlarken çalıştır sonucunu container da tut demek
    @Bean
    public List<Employee> init() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("1", "Furkan", "Elidolu"));
        employees.add(new Employee("2", "Ahmet", "Elidolu"));
        employees.add(new Employee("3", "Mehmet", "Elidolu"));
        employees.add(new Employee("4", "Ali", "Elidolu"));
        employees.add(new Employee("5", "Veli", "Elidolu"));
        return employees;
    }

}

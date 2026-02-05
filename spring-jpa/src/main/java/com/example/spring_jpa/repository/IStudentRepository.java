package com.example.spring_jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.spring_jpa.entities.Student;

@Repository
public interface IStudentRepository extends JpaRepository<Student, String> {

    // Buralara kendi özel metodumuzu yazacağız

}

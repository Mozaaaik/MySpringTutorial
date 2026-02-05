
package com.example.spring_jpa.services;

import java.util.List;
import java.util.Optional;

import com.example.spring_jpa.entities.Student;

public interface IStudentService {

    public Student saveStudent(Student student);

    public List<Student> getAllStudents();

    public Optional<Student> getStudentById(String id);

    public void deleteStudentById(String id);

    public Student updateStudent(String id, Student updateStudent);
}
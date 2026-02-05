
package com.example.spring_jpa.controller;

import java.util.List;

import com.example.spring_jpa.entities.Student;

public interface IStudentController {

    public Student saveStudent(Student student);

    public List<Student> getAllStudents();

    public Student getStudentById(String id);

    public void deleteStudentById(String id);

    public Student updateStudent(String id, Student updateStudent);
}
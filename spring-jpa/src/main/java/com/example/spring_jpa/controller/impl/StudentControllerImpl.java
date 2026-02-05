package com.example.spring_jpa.controller.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_jpa.controller.IStudentController;
import com.example.spring_jpa.entities.Student;
import com.example.spring_jpa.services.IStudentService;

@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl implements IStudentController {

    @Autowired
    private IStudentService studentService;

    @Override
    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @Override
    @GetMapping("/list")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @Override
    @GetMapping("/list/{id}")
    public Student getStudentById(@PathVariable String id) {
        return studentService.getStudentById(id).orElse(null); // Optional
    }

    @Override
    @DeleteMapping("/delete/{id}")
    public void deleteStudentById(@PathVariable String id) {
        studentService.deleteStudentById(id);
    }

    @Override
    @PutMapping("/update/{id}")
    public Student updateStudent(@PathVariable String id, @RequestBody Student updateStudent) {
        return studentService.updateStudent(id, updateStudent);
    }

}

package com.example.spring_jpa.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring_jpa.entities.Student;
import com.example.spring_jpa.repository.IStudentRepository;
import com.example.spring_jpa.services.IStudentService;

@Service
public class IStudentServiceImpl implements IStudentService {

    @Autowired
    private IStudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getStudentById(String id) {

        Optional<Student> optional = studentRepository.findById(id);

        if (optional.isPresent()) {
            return optional;
        }

        return null;
    }

    @Override
    public void deleteStudentById(String id) {
        studentRepository.deleteById(id);
    }

    @Override
    public Student updateStudent(String id, Student updateStudent) {
        Student dbStudent = getStudentById(id).get();
        if (updateStudent != null) {
            dbStudent.setFirstName(updateStudent.getFirstName());
            dbStudent.setLastName(updateStudent.getLastName());
            dbStudent.setBirthDate(updateStudent.getBirthDate());
        }
        return studentRepository.save(dbStudent);
    }
}

package com.example.spring_jpa.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.spring_jpa.dto.DtoStudent;
import com.example.spring_jpa.dto.DtoStudentIU;
import com.example.spring_jpa.entities.Student;
import com.example.spring_jpa.repository.IStudentRepository;
import com.example.spring_jpa.services.IStudentService;

import lombok.RequiredArgsConstructor;
import com.example.spring_jpa.mapper.IStudentMapper;

@Service
@RequiredArgsConstructor // Lombok ile constructor oluşturur.
public class StudentServiceImpl implements IStudentService {

    private final IStudentRepository studentRepository;
    private final IStudentMapper studentMapper;

    @Override
    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU) {
        Student student = studentMapper.toEntity(dtoStudentIU);
        Student dbStudent = studentRepository.save(student); // Hibernate student sınıfı ile veritabanına kaydeder.
        return studentMapper.toDto(dbStudent);
    }

    @Override
    public List<DtoStudent> getAllStudents() {
        List<Student> studentList = studentRepository.findAll();
        List<DtoStudent> dtoStudentList = studentMapper.toDto(studentList);
        return dtoStudentList;
    }

    @Override
    public DtoStudent getStudentById(String id) {

        Optional<Student> optional = studentRepository.findById(id);

        if (optional.isPresent()) {
            Optional<Student> student = studentRepository.findById(id);
            DtoStudent dtoStudent = studentMapper.toDto(student.get());
            return dtoStudent;
        }

        return null;
    }

    @Override
    public void deleteStudentById(String id) {
        studentRepository.deleteById(id);
    }

    @Override
    public DtoStudent updateStudent(String id, DtoStudentIU updateStudent) {
        Optional<Student> optional = studentRepository.findById(id);
        if (optional.isPresent()) {
            Student dbStudent = optional.get();
            dbStudent.setFirstName(updateStudent.getFirstName());
            dbStudent.setLastName(updateStudent.getLastName());
            dbStudent.setBirthDate(updateStudent.getBirthDate());

            Student updatedStudent = studentRepository.save(dbStudent); // Hibernate student sınıfı ile veritabanına
                                                                        // kaydeder.
            return studentMapper.toDto(updatedStudent);
        }
        return null;
    }
}

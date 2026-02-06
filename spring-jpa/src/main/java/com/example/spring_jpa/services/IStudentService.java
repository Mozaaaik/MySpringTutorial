
package com.example.spring_jpa.services;

import java.util.List;

import com.example.spring_jpa.dto.DtoStudent;
import com.example.spring_jpa.dto.DtoStudentIU;

public interface IStudentService {

    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(String id);

    public void deleteStudentById(String id);

    public DtoStudent updateStudent(String id, DtoStudentIU updateStudent);
}
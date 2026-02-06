
package com.example.spring_jpa.controller;

import java.util.List;

import com.example.spring_jpa.dto.DtoStudent;
import com.example.spring_jpa.dto.DtoStudentIU;

public interface IStudentController {

    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(String id);

    public void deleteStudentById(String id);

    public DtoStudent updateStudent(String id, DtoStudentIU updateStudent);
}
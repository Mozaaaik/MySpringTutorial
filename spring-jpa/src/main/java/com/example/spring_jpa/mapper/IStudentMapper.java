package com.example.spring_jpa.mapper;

import org.mapstruct.Mapper;

import com.example.spring_jpa.dto.DtoStudent;
import com.example.spring_jpa.dto.DtoStudentIU;
import com.example.spring_jpa.entities.Student;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IStudentMapper {

    Student toEntity(DtoStudentIU dtoStudentIU); // Bana DtoStudentIU alıp Student veren bir metot lazım, adını da
                                                 // toEntity koydum. Detayları sen hallet.

    DtoStudent toDto(Student student); // Bana Student alıp DtoStudent veren bir metot lazım, adını da toDto koydum.
                                       // Detayları sen hallet.

    List<DtoStudent> toDto(List<Student> student); // Detayları sen hallet.
}

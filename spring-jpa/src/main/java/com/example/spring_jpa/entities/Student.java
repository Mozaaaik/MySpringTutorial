package com.example.spring_jpa.entities;

import java.sql.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // This tells Hibernate that this class is a database table.
@Table(name = "students") // This tells Hibernate the name of the table.
@Data // Getters and Setters
@NoArgsConstructor // No argument constructor
@AllArgsConstructor // All argument constructor
public class Student {

    @Id // This tells Hibernate that this field is the primary key.
    @Column(name = "id") // This tells Hibernate the name of the column.
    @GeneratedValue(strategy = GenerationType.UUID) // This tells Hibernate to generate a UUID for this field.
    private String id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "birth_date", nullable = true)
    private Date birthDate;
}

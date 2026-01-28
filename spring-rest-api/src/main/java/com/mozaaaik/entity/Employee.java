package com.mozaaaik.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    private String id;
    private String firstName;
    private String lastName;

}

// Entity sınıfı veritabanı tablosu ile eşleşir
// Lombok ile getter, setter, noargs constructor, allargs constructor otomatik
// olarak oluşturulur

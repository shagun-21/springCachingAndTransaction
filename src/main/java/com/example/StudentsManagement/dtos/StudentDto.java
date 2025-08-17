package com.example.StudentsManagement.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class StudentDto {
    private Long id;
    private String name;

    @Override
    public String toString() {
        return "StudentDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

package com.kej.college.entity;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.Data;
@Entity
@Data
public class Departments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nameOfDepartment;

    @ElementCollection
    @CollectionTable(name = "department_courses",
            joinColumns = @JoinColumn(name = "department_id"))
    @Column(name = "course")
    private List<String> courses;
}
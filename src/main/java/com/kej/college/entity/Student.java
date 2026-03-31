package com.kej.college.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    @Id @GeneratedValue
    private Long id;

    private String studentId;


    @OneToOne
    private User user;

    @ManyToOne
    private College college;
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Departments department;
}
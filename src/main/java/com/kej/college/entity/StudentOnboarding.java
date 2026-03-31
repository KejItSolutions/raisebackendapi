package com.kej.college.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentOnboarding {

    @Id @GeneratedValue
    private Long id;

    private String studentName;
    private String studentPhone;
    private String parentPhone;
    private String studentId;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    private College college;
}
package com.kej.college.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CollegeAdmin {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
private String collegeAdminFullName;
private String collegeAdminEmail;
private String collegeAdminPhone;
private String collegeAdminUserName;
private String collegeAdminPassword;

}

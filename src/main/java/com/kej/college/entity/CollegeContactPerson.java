package com.kej.college.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity

@Data
public class CollegeContactPerson {
	@Id
	private Integer id;
}

package com.kej.college.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kej.college.entity.College;

@Repository
public interface CollegeRepository extends JpaRepository<College, Long> {

	Optional<College> findByCollegeCode(String collegeCode);

    List<College> findByKejAdminId(Long kejAdminId);
}
package com.kej.college.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kej.college.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByCollegeId(Long collegeId);

    Optional<Student> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
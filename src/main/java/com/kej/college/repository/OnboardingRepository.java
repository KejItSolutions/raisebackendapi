package com.kej.college.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kej.college.entity.StudentOnboarding;

import jakarta.transaction.Status;

@Repository
public interface OnboardingRepository extends JpaRepository<StudentOnboarding, Long> {

    Optional<StudentOnboarding> findByStudentPhone(String studentPhone);

    Optional<StudentOnboarding> findByStudentPhoneAndCollegeId(String phone, Long collegeId);

    boolean existsByStudentPhone(String studentPhone);

    List<StudentOnboarding> findByCollegeId(Long collegeId);

    List<StudentOnboarding> findByStatus(Status status);
}

package com.kej.college.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kej.college.entity.User;

import io.lettuce.core.models.role.RedisInstance.Role;
import jakarta.transaction.Status;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByPhone(String phone);

    boolean existsByPhone(String phone);

    List<User> findByCollegeId(Long collegeId);

    List<User> findByStatus(Status status);

    List<User> findByCollegeIdAndRole(Long collegeId, Role role);
}

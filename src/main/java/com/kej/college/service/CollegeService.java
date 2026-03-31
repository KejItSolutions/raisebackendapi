package com.kej.college.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kej.college.dto.CollegeDto;
import com.kej.college.entity.College;
import com.kej.college.entity.Role;
import com.kej.college.entity.Status;
import com.kej.college.entity.User;
import com.kej.college.repository.CollegeRepository;
import com.kej.college.repository.UserRepository;
import com.kej.college.util.SecurityUtil;



@Service
public class CollegeService {

    @Autowired CollegeRepository collegeRepo;
    @Autowired UserRepository userRepo;

    public void create(CollegeDto dto) {

        User kejAdmin = userRepo.findById(SecurityUtil.getUserId()).orElseThrow();

        College college = new College();
        college.setCollegeName(dto.getName());
        college.setCollegeCode(dto.getCode());
        college.setKejAdmin(kejAdmin);

        collegeRepo.save(college);

        User admin = new User();
        admin.setPhone(dto.getAdminPhone());
        admin.setRole(Role.COLLEGE_ADMIN);
        admin.setCollege(college);
        admin.setStatus(Status.APPROVED);

        userRepo.save(admin);
    }
}
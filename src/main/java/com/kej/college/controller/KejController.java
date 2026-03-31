package com.kej.college.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kej.college.dto.CollegeDto;
import com.kej.college.service.CollegeService;

@RestController
@RequestMapping("/api/kej")
public class KejController {

    @Autowired CollegeService service;

    @PostMapping("/college")
    public String create(@RequestBody CollegeDto dto) {
        service.create(dto);
        return "College Created";
    }
}
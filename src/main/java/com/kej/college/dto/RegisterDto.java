package com.kej.college.dto;

import lombok.Data;

@Data
public class RegisterDto {

    private String studentName;
    private String studentPhone;

    private String parentPhone;

    private String studentId;

    private String otp;
}

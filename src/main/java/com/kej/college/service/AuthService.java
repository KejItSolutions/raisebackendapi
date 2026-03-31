package com.kej.college.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kej.college.dto.AuthResponse;
import com.kej.college.entity.Status;
import com.kej.college.entity.User;
import com.kej.college.repository.UserRepository;
import com.kej.college.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private OtpService otpService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private SessionService sessionService;

    /**
     * 🔥 Send OTP
     */
    public void sendOtp(String phone) {
        otpService.sendOtp(phone);
    }

    /**
     * 🔥 Login with OTP
     */
    public AuthResponse login(String phone, String otp) {

        // OTP validation
        if (!otpService.verify(phone, otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        // fetch user
        User user = userRepo.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // approval check
        if (user.getStatus() != Status.APPROVED) {
            throw new RuntimeException("User not approved yet");
        }

        // generate tokens
        String access = jwtUtil.generate(user);
        String refresh = UUID.randomUUID().toString();

        // store session (stateful)
        sessionService.createSession(user.getId(), refresh);

        // handle null college (for KEJ_ADMIN)
        Long collegeId = (user.getCollege() != null)
                ? user.getCollege().getId()
                : null;

        // return response
        return new AuthResponse(
                access,
                refresh,
                user.getId(),
                user.getRole().name(),
                collegeId
        );
    }
}
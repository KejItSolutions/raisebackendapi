package com.kej.college.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class OtpService {

    private static final String OTP_PREFIX = "otp:";

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    /**
     * 🔥 Send OTP (store in Redis)
     */
    public void sendOtp(String phone) {

        // generate 4-digit OTP
        String otp = String.valueOf(1000 + new Random().nextInt(9000));

        String key = OTP_PREFIX + phone;

        // store OTP with expiry (2 minutes)
        redisTemplate.opsForValue().set(key, otp, 2, TimeUnit.MINUTES);

        // 🔥 For now print (later integrate SMS API)
        System.out.println("OTP for " + phone + " = " + otp);
    }

    /**
     * 🔥 Verify OTP
     */
    public boolean verify(String phone, String otp) {

        String key = OTP_PREFIX + phone;

        String storedOtp = redisTemplate.opsForValue().get(key);

        if (storedOtp == null) {
            throw new RuntimeException("OTP expired or not found");
        }

        if (!storedOtp.equals(otp)) {
            return false;
        }

        // 🔥 Delete OTP after successful verification
        redisTemplate.delete(key);

        return true;
    }
}
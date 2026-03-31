package com.kej.college.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.kej.college.entity.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {

    private final String SECRET = "kej-secret";

    public String generate(User user) {
        return Jwts.builder()
                .claim("userId", user.getId())
                .claim("role", user.getRole().name())
                .claim("collegeId", user.getCollege().getId())
                .setExpiration(new Date(System.currentTimeMillis() + 15 * 60 * 1000))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public Claims extract(String token) {
        return Jwts.parser().setSigningKey(SECRET)
                .parseClaimsJws(token).getBody();
    }
}
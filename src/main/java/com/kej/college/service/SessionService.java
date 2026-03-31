package com.kej.college.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class SessionService {

    private static final String SESSION_PREFIX = "session:user:";

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    /**
     * 🔥 Create Session (Login)
     */
    public void createSession(Long userId, String refreshToken) {

        String key = SESSION_PREFIX + userId;

        // Store refresh token in Redis with expiry (7 days)
        redisTemplate.opsForValue().set(key, refreshToken, 7, TimeUnit.DAYS);
    }

    /**
     * 🔥 Validate Session (Used in JWT Filter)
     */
    public boolean validate(Long userId) {

        String key = SESSION_PREFIX + userId;

        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    /**
     * 🔥 Get Refresh Token
     */
    public String getRefreshToken(Long userId) {

        String key = SESSION_PREFIX + userId;

        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 🔥 Delete Session (Logout)
     */
    public void deleteSession(Long userId) {

        String key = SESSION_PREFIX + userId;

        redisTemplate.delete(key);
    }

    /**
     * 🔥 Refresh Session (Extend expiry)
     */
    public void refreshSession(Long userId) {

        String key = SESSION_PREFIX + userId;

        if (Boolean.TRUE.equals(redisTemplate.hasKey(key))) {
            redisTemplate.expire(key, 7, TimeUnit.DAYS);
        }
    }

    /**
     * 🔥 Logout from ALL devices (future ready)
     */
    public void deleteAllSessions(Long userId) {
        deleteSession(userId);
    }
}
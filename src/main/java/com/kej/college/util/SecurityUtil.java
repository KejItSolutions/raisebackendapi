package com.kej.college.util;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

 
   // Get current logged-in userId from JWT
     
    public static Long getUserId() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication.getPrincipal() == null) {
            throw new RuntimeException("User not authenticated");
        }

        Object principal = authentication.getPrincipal();

        // We set userId in JwtFilter as principal
        if (principal instanceof Long) {
            return (Long) principal;
        }

        // fallback (if stored as String)
        if (principal instanceof String) {
            return Long.parseLong((String) principal);
        }

        throw new RuntimeException("Invalid authentication principal");
    }
}
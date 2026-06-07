package com.hms.user.userms.jwt;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Component
public class JwtUtil {

    private static final Long JWT_TOKEN_VALIDITY = 5 * 60 * 60L; // 5 hours
    private static final String SECRET =
            "14d86c2a843d8a7212a0b7f77160ca8967a7515d6a8ad390a91e830b3e676c27c2fd0162b35427dba2378e4e9c0299d3c3c73ddd8e35c0caf9d88ffacff3d5b9";

    // Called from controller or filter
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        CustomUserDetails user=(CustomUserDetails) userDetails;
        claims.put("id", user.getId());
        claims.put("email", user.getEmail());
        claims.put("role", user.getRole());
        claims.put("name", user.getName());
        claims.put("profileId", user.getProfileId());
        claims.put("specialization", user.getSpecialization());
        return doGenerateToken(claims, userDetails.getUsername());
    }

    // Actual JWT creation logic
    private String doGenerateToken(Map<String, Object> claims, String subject) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(
                        new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY * 1000)
                )
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }
}

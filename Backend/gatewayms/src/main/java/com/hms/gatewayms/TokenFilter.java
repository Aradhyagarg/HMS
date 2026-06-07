package com.hms.gatewayms;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Component
public class TokenFilter extends AbstractGatewayFilterFactory<TokenFilter.Config> {

    private static final String SECRET =
            "14d86c2a843d8a7212a0b7f77160ca8967a7515d6a8ad390a91e830b3e676c27c2fd0162b35427dba2378e4e9c0299d3c3c73ddd8e35c0caf9d88ffacff3d5b9";

    //private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    public TokenFilter() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {

            String path = exchange.getRequest().getPath().toString();
            String method = exchange.getRequest().getMethod().name();

            // Allow login & register without token, and allow all OPTIONS (preflight)
            if (method.equals("OPTIONS") || 
                path.endsWith("/user/login") || 
                path.endsWith("/user/register") ||
                path.endsWith("/user/reset-password") ||
                path.endsWith("/user/forgot-password") ||
                path.endsWith("/user/login/") || 
                path.endsWith("/user/register/") ||
                path.endsWith("/user/reset-password/") ||
                path.endsWith("/user/forgot-password/")) {
                return chain.filter(exchange);
            }

            HttpHeaders headers = exchange.getRequest().getHeaders();

            if (!headers.containsKey(HttpHeaders.AUTHORIZATION)) {
                throw new RuntimeException("Authorization header is missing");
            }

            String authHeader = headers.getFirst(HttpHeaders.AUTHORIZATION);

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                throw new RuntimeException("Authorization header is invalid");
            }

            String token = authHeader.substring(7);

            try {
                SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
                Jwts.parserBuilder()
                        .setSigningKey(key)
                        .build()
                        .parseClaimsJws(token);
            } catch (io.jsonwebtoken.ExpiredJwtException e) {
                System.out.println("Token expired: " + e.getMessage());
                throw new RuntimeException("Token is expired");
            } catch (io.jsonwebtoken.security.SignatureException e) {
                System.out.println("Token signature mismatch: " + e.getMessage());
                throw new RuntimeException("Token signature is invalid");
            } catch (Exception e) {
                System.out.println("JWT error: " + e.getClass().getName() + " - " + e.getMessage());
                throw new RuntimeException("Token is invalid");
            }

            return chain.filter(exchange);
        };
    }

    public static class Config {
    }
}

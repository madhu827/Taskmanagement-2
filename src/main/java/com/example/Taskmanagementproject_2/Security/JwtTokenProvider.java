package com.example.Taskmanagementproject_2.Security;

import com.example.Taskmanagementproject_2.Exception.ApiException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    // 🔐 Must be at least 32 characters for HS256
    private static final String JWT_SECRET =
            "my-super-secret-key-my-super-secret-key-12345";

    private final Key key = Keys.hmacShaKeyFor(
            JWT_SECRET.getBytes(StandardCharsets.UTF_8)
    );

    public String generateToken(Authentication authentication) {

        String email = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime() + 3600000); // 1 hour

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(currentDate)
                .setExpiration(expireDate)
                .signWith(key) // ✅ modern & correct
                .compact();
    }

    public String getEmailFromToken(String token) {

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key) // ✅ same key used to sign
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
    public boolean validateToken(String token){
        try {
            Jwts.parser().setSigningKey(key)
                    .parseClaimsJws(token);
            return true;

        }
        catch(Exception e){
            throw new ApiException("Token issue:"+e.getMessage());
        }
    }
}

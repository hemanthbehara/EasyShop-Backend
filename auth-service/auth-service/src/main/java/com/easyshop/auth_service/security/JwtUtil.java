package com.easyshop.auth_service.security;


import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Jwts;

import java.util.Date;

@Component
public class JwtUtil {
    private static final String SECRET_KEY = "EASYSHOP-HEMANTH-BEHARA-SECRECTKE";
    private static final long EXP_TIME = 1000*60*60;

    public String generatoken(String username,Long userId , String role){
        return Jwts.builder()
                .setSubject(username)
                .claim("userId",userId)
                .claim("role",role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXP_TIME))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

}

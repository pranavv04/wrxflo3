package com.example.quizpoll.services;

import com.example.quizpoll.entities.Users;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    @Value("${jwt.secretKey}")
    private String secretKey;



    public SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(Users user){
        return Jwts
                .builder()
                .claim("name" ,user.getName() )
                .claim("role", user.getRole())
                .subject(user.getName())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 3600000L * 8))
                .signWith(getSecretKey(),SignatureAlgorithm.HS384)
                .compact();
    }

    public String getUserRoleFromToken(String token){
         return parseToken(token).get("role" , String.class);

    }
    public Claims parseToken(String token){
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }

    public String getUserNameFromToken(String token){
        Claims claims = parseToken(token);
        return claims.getSubject();
    }


}

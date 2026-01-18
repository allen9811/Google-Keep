package com.alex.googlekeep.authservice.service.impl;

import com.alex.googlekeep.authservice.entity.Role;
import com.alex.googlekeep.authservice.entity.UserEntity;
import com.alex.googlekeep.authservice.service.JwtService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Service
public class JwtServiceImpl implements JwtService {

    private final SecretKey secretKey;

    private final long expirationMillis;

    private final String jwtIssuer;

    public JwtServiceImpl(@Value("${app.jwt.secret}") String secret, @Value("${app.jwt.expiration-minutes}") Long expirationMillis,
                            @Value("${app.jwt.issuer}") String jwtIssuer) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes());
        this.expirationMillis = expirationMillis * 60000L;
        this.jwtIssuer = jwtIssuer;
    }

    public String generateToken(UserEntity user) {

        List<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .toList();


        return Jwts.builder()
                .issuer(jwtIssuer)
                .subject(String.valueOf(user.getId()))
                .claim("username", user.getUsername())
                .claim("role", roles)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expirationMillis))
                .signWith(secretKey)
                .compact();
    }


}

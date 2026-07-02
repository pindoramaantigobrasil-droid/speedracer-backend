package com.speedracer_backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(
                secret.getBytes(StandardCharsets.UTF_8)
        );
    }

    private Claims getClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

    }

    public String gerarToken(String email, String role) {

        Date agora = new Date();

        Date validade = new Date(
                agora.getTime() + expiration
        );

        return Jwts.builder()

                .setSubject(email)

                .claim("role", role)

                .setIssuedAt(agora)

                .setExpiration(validade)

                .signWith(getKey(), SignatureAlgorithm.HS256)

                .compact();

    }

    public String getEmail(String token) {

        return getClaims(token).getSubject();

    }

    public String getRole(String token) {

        return getClaims(token)
                .get("role", String.class);

    }

    public Date getExpiracao(String token) {

        return getClaims(token)
                .getExpiration();

    }

    public boolean tokenValido(String token) {

        try {

            Claims claims = getClaims(token);

            return claims.getExpiration().after(new Date());

        } catch (JwtException | IllegalArgumentException e) {

            return false;

        }

    }

}
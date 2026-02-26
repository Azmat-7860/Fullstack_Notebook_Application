package com.ak.security;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;

@Component
public class JwtUtil {

    private static final String SECRET = "my-secret-key";
    private static final long EXPIRY = 60 * 60 * 1000;

    private final Algorithm algorithm = Algorithm.HMAC256(SECRET);

    public String generateToken(String email) {
        return JWT.create()
                .withSubject(email)   // email is identity
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRY))
                .sign(algorithm);
    }

    public String getEmail(String token) {
        return JWT.require(algorithm).build().verify(token).getSubject();
    }
}
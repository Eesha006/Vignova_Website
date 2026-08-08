package com.vignova.portal.auth.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

/**
 * Issues and validates JWTs. Access tokens are short-lived (default 1
 * hour) so a leaked token has a small blast radius; refresh tokens are
 * longer-lived (default 30 days) and only ever used to mint a new
 * access token via POST /api/auth/refresh, never sent with ordinary
 * API requests.
 */
@Service
public class JwtService {

    private final SecretKey signingKey;
    private final long accessTokenTtlMs;
    private final long refreshTokenTtlMs;

    public JwtService(
            @Value("${vignova.jwt.secret}") String secret,
            @Value("${vignova.jwt.access-ttl-ms:3600000}") long accessTokenTtlMs,
            @Value("${vignova.jwt.refresh-ttl-ms:2592000000}") long refreshTokenTtlMs) {
        this.signingKey = Keys.hmacShaKeyFor(secret.getBytes());
        this.accessTokenTtlMs = accessTokenTtlMs;
        this.refreshTokenTtlMs = refreshTokenTtlMs;
    }

    public String generateAccessToken(String email, String role) {
        return generateToken(email, Map.of("role", role, "type", "access"), accessTokenTtlMs);
    }

    public String generateRefreshToken(String email) {
        return generateToken(email, Map.of("type", "refresh"), refreshTokenTtlMs);
    }

    private String generateToken(String subject, Map<String, Object> claims, long ttlMs) {
        Date now = new Date();
        return Jwts.builder()
                .setSubject(subject)
                .addClaims(claims)
                .setIssuedAt(now)
                .setExpiration(new Date(now.getTime() + ttlMs))
                .signWith(signingKey)
                .compact();
    }

    /**
     * Throws JwtException (expired, malformed, bad signature) — callers treat any
     * exception here as "not authenticated," never distinguishing the reason to the
     * client.
     */
    public Claims parse(String token) throws JwtException {
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean isRefreshToken(Claims claims) {
        return "refresh".equals(claims.get("type"));
    }
}

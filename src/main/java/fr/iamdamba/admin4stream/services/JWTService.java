package fr.iamdamba.admin4stream.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Service for handling JWT
 */
@Service
public class JWTService {
    /**
     * Secret key String for JWT
     */
    @Value("${jwt.secret}")
    private String secretKey;

    /**
     * Validity for JWT
     */
    private static final long VALIDITY = TimeUnit.MINUTES.toMillis(30); // 30 minutes

    /**
     * Generate JWT
     *
     * @param userDetails - the user details
     * @param role        - the role of the user
     */
    public String generateToken(UserDetails userDetails, String role) {
        Map<String, String> claims = new HashMap<>();
        claims.put("role", role);


        return Jwts
                .builder()
                .claims(claims)
                .subject(userDetails.getUsername())
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusMillis(VALIDITY)))
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Refresh by generating a new JWT token
     *
     * @param oldToken - the old JWT token
     */
    public String refreshToken(String oldToken) {
        if (!isTokenExpirationValid(oldToken)) {
            return "";
        }

        Claims oldClaims = getClaims(oldToken);
        String username = oldClaims.getSubject();
        Map<String, String> roleClaim = new HashMap<>();

        roleClaim.put("role", oldClaims.get("role", String.class));

        return Jwts.builder()
                .claims(roleClaim).subject(username)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusMillis(VALIDITY)))
                .signWith(getSecretKey()).compact();
    }

    /**
     * Get secret key object
     */
    private SecretKey getSecretKey() {
        byte[] key = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(key);
    }

    /**
     * Extract user with email from access token
     *
     * @param jwtToken - acces token
     */
    public String extractUsername(String jwtToken) {
        Claims claims = getClaims(jwtToken);
        return claims.getSubject();
    }

    /**
     * Get claims from JWT token
     *
     * @param jwtToken - the JWT token
     */
    private Claims getClaims(String jwtToken) {
        Claims claims = Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(jwtToken).getPayload();
        return claims;
    }

    /**
     * Check if token expiration is still valid
     *
     * @param jwtToken - the JWT token
     */
    public boolean isTokenExpirationValid(String jwtToken) {
        try {
            // Verify if the token is valid
            Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(jwtToken);

            Claims claims = getClaims(jwtToken);
            return claims.getExpiration().after(Date.from(Instant.now()));
        } catch (Exception e) {
            // If the token is not valid
            return false;
        }
    }
}

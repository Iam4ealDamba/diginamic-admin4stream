package fr.iamdamba.admin4stream.config.jwt;

import fr.iamdamba.admin4stream.constants.SecurityConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtGenerator {
    @Value("${jwt.secret}")
    private String secretKey;

    protected final Log logger = LogFactory.getLog(this.getClass());

    /**
     * Generate token from authentication and return it
     *
     * @param authentication
     * @return
     */
    public String generateToken(Authentication authentication) {
        String username = authentication.getName();
        Date current = new Date();
        Date expiredAt = new Date(current.getTime() + SecurityConstants.JWT_EXPIRATION);

        String token = Jwts.builder()
                .setSubject(username)
                .setIssuedAt(current)
                .setExpiration(expiredAt)
                .signWith(getSecretKey())
                .compact();

        return token;
    }

    /**
     * Get username from token
     *
     * @param token
     * @return
     */
    public String getUsernameFromToken(String token) {
        Claims claims = getClaims(token);
        return claims.getSubject();
    }

    /**
     * Get claims from token
     *
     * @param token
     * @return
     */
    public Claims getClaims(String token) {
        return Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token).getPayload();
    }

    /**
     * Get secret key
     *
     * @return
     */
    public SecretKey getSecretKey() {
        byte[] key = Base64.getDecoder().decode(secretKey);
        return Keys.hmacShaKeyFor(key);
    }

    /**
     * Validate token
     *
     * @param token
     * @return
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().verifyWith(getSecretKey()).build().parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            logger.debug(new AuthenticationCredentialsNotFoundException("Invalid token"));
            return false;
        }
    }
}

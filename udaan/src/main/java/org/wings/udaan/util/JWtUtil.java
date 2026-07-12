package org.wings.udaan.util;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;


@Component
public class JWtUtil {

    @Value("${secret_key}")
    private String secretKey;


    long exp = 20000 * 60 * 1000;

    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        return Jwts.builder()
                .claims(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(exp + System.currentTimeMillis())) // 10 Ghante ki expiry
                .signWith(getSigningKey())
                .compact();
    }

    // 3. Get All Claims (Token ko parse karke poora data nikalna)
    private Claims getClaim(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey()) // 1. setSigningKey ki jagah verifyWith()
                .build()                     // 2. build() lagana mandatory hai
                .parseSignedClaims(token)    // 3. parseClaimsJws ki jagah parseSignedClaims()
                .getPayload();               // 4. getBody() ki jagah getPayload()
    }

    // 5. Get Username (Extract Subject)
    public String getUsername(String token) {
        return getClaim(token).getSubject();
    }

    // 6. Get Expiration Date
    public Date getExpirationDate(String token) {
        return getClaim(token).getExpiration();
    }


    // 7. Validate Token
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUsername(token);
        // Token ka username match hona chahiye aur token expired nahi hona chahiye
        return (username.equals(userDetails.getUsername()) && !getExpirationDate(token).before(new Date()));
    }




}

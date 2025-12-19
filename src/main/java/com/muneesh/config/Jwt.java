package com.muneesh.config;

import io.jsonwebtoken.Jwts;
 import io.jsonwebtoken.security.Keys;
import com.muneesh.enums.Role;
import org.springframework.stereotype.Component;


import java.security.Key;
import java.util.Date;
@Component
public class Jwt {

/*
    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
*/
private static final String SECRET = "MySuperSecretKeyMySuperSecretKey"; // 32+ chars
    private static final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());


    public static String generateToken(String userid, Role role, long expiryTimeMillis) {
        return Jwts.builder()//is used to create a new JWT
                .setSubject(userid)
                .claim("role",  role.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiryTimeMillis))
                .signWith(key).compact();
    }

    public static boolean validatetoken(String token, String userid) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key).
                    build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String extractUserid(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key).build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public static String extractRole(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key).build()
                .parseClaimsJws(token)
                .getBody()
                .get("role" ,String.class);

    }

}
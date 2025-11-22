package com.security_jwt.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.function.Function;

@Service
public class JwtService {

    private final String KEY = "unacontarsenasuperseguraesesta4521479512432546584214674569841";

    public String getToken(UserDetails userDetails){
        return Jwts
                .builder()
                .setClaims(new HashMap<>())
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 24))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getKey() {
        byte[] byteKey = Decoders.BASE64.decode(KEY);
        return Keys.hmacShaKeyFor(byteKey);
    }

    public String getUsermaneFromToken(String token) {
        return getClaims(token, Claims::getSubject);
    }

    public boolean isTokenValido(String token, UserDetails userDetails) {
        final String usermane = getUsermaneFromToken(token);

        return usermane.equals(userDetails.getUsername()) && !isTokenExpirado(token);
    }

    private <T> T getClaims(String token, Function<Claims, T> extraerClaim) {
        final Claims allClaims = getAllClaims(token);

        return extraerClaim.apply(allClaims);
    }

    private Claims getAllClaims(String token) {
        return Jwts
                .parserBuilder()
                .setSigningKey(getKey())
                .build()

                .parseClaimsJws(token)
                .getBody();
    }

    private boolean isTokenExpirado(String token) {
        return getFechaExpiracion(token).before(new Date());
    }

    private Date getFechaExpiracion(String token) {
        return getClaims(token, Claims::getExpiration);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

/**
 *
 * @author Mohammad
 */
@Component
public class TokenUtil {

    public final String SUB = "sub";
    public final String Created = "created";
    @Value("${auth.Exp}")
    public Long TokenExp = 604800l;
    @Value("${auth.Secret}")
    public String authSecret;

    public String generatToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap();
        claims.put(SUB, userDetails.getUsername());
        claims.put(Created, new Date());
        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, authSecret)
                .setExpiration(genratExp())
                .compact();
    }

    public String getUserNameToken(String token) {
       return extractClaims(token).getSubject();
    }
    public Claims extractClaims(String token){
        try {
            return Jwts.parser().setSigningKey(authSecret).parseClaimsJws(token).getBody();
        } catch (Exception ex) {
            return null;
        }
    }

    public Date genratExp() {

        return new Date(System.currentTimeMillis() + TokenExp * 1000);
    }
public boolean isExp(){
    
    return genratExp().before(new Date());
}
boolean isTokenValid(String token/*, UserDetails user*/) {
            String username= getUserNameToken(token);
            return(/*username.equals(user.getUsername())&&*/!isExp());
    }
}

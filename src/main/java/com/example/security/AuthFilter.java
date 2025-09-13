/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.security;

//import java.io.IOException;

import io.jsonwebtoken.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import static jdk.jpackage.internal.Arguments.CLIOptions.context;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.web.filter.OncePerRequestFilter;

/**
 *
 * @author Mohammad
 */
public class AuthFilter extends OncePerRequestFilter {

    @Value("${auth.header}")
    private String TokenHeader;
    @Autowired
    private UserService userService;
    @Autowired
    public TokenUtil tokenUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest hsr, HttpServletResponse hsr1, FilterChain fc) throws ServletException, IOException, java.io.IOException {
        final String header = hsr.getHeader(TokenHeader);

        final SecurityContext securityContext = SecurityContextHolder.getContext();
        System.out.println("filter" + securityContext);
        if (header != null && securityContext.getAuthentication()== null) {
            String token = header.substring(7);
            String username = tokenUtil.getUserNameToken(token);
            if (!username.isEmpty()) {
                UserDetails user = userService.loadUserByUsername(username);
                if (tokenUtil.isTokenValid(token/*, user*/)) {
                    System.out.println("authFilterIfValid  " + user.getAuthorities());
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(hsr));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                    System.out.println("authFilterIfValid  " + SecurityContextHolder.getContext());
                }
            }
        }

        fc.doFilter(hsr, hsr1);
    }

}

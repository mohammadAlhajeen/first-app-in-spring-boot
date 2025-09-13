/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package com.example.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Mohammad
 */
@RestController
@RequestMapping("/api/v0.1/auth")
public class AuthRestController {

    @Autowired
    TokenUtil tokenUtil;
    @Autowired
    UserService userService;

    @Autowired
    AuthenticationManager authenticationManager;

    @PostMapping(value = {"", "/"})
    public jwtResponse signin(@RequestBody SignInRequest signIn) {
        System.out.println("hi i am auth");

        UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(
                signIn.getUsername(), signIn.getPassword());
        System.out.println("hi i am holdUserNamePassword" + usernamePassword);
        final Authentication auth = authenticationManager.authenticate(usernamePassword);
        System.out.println("hi i am pass authManager");
        SecurityContextHolder.getContext().setAuthentication(auth);
        System.out.println("controler " + SecurityContextHolder.getContext());

        UserDetails userDetails = userService.loadUserByUsername(signIn.getUsername());

        String token = tokenUtil.generatToken(userDetails);
        jwtResponse res = new jwtResponse(token);
        return res;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.security;

import com.example.security.AppUser;
import com.example.security.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 *
 * @author Mohammad
 */
@Component
public class FirstTime implements CommandLineRunner {
   public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    @Autowired
    UserService userService;
    @Override
    public void run(String... args) throws Exception {
        System.out.println("hi i am add ");
        if (userService.isEmpty()) {
            AppUser user=new AppUser("Mohammad","hajeen595@gmail","password123");
            userService.save(user);
        }
    


    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.erorr1;

import org.springframework.http.HttpStatus;

/**
 *
 * @author Mohammad
 */
public class ConflictExp extends ApiBaseException {

    public ConflictExp(String message) {
        super(message);
    }

    @Override
    public HttpStatus httpStatus() {
        return HttpStatus.CONFLICT;
    }
    
}

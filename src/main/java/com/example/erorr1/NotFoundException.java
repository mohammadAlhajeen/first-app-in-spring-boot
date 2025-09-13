/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.erorr1;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 *
 * @author Mohammad
 */
public class NotFoundException extends ApiBaseException{

    public NotFoundException(String message){
        super(message); 
        
               
    } 
    public HttpStatus httpStatus(){
        return HttpStatus.NOT_FOUND;
    }
}

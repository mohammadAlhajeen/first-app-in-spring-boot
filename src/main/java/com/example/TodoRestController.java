/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/RestController.java to edit this template
 */
package com.example;

import com.example.erorr1.NotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;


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
@RequestMapping("/api/v0.1/todo")
public class TodoRestController {

    @Autowired
    TodoService todoService;

    @GetMapping("")
    public List<Todo> findAll() { 
        System.out.println("ssssssssssssssssssssssssssssssss");
        return todoService.findAll();
       
    }

    @PostMapping("/1")
    public Todo getById(@RequestBody int id) {

        try {
            return todoService.getById(id);
        } catch (NoSuchElementException e) {
            throw new NotFoundException(String.format("%s is not  found", id));
        }

    }

    @PostMapping("")
    public Todo insert(@Valid @RequestBody Todo todo) {
      
        return todoService.insert(todo);
    }

    @DeleteMapping("")
    public ResponseEntity<String> DeleteById(@RequestBody int id) {

        todoService.delete(id);
        return new ResponseEntity<>(id + "id", HttpStatus.OK);
    }

}

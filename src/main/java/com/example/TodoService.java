
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Service.java to edit this template
 */
package com.example;

import com.example.erorr1.ConflictExp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Mohammad
 */
@Service
public class TodoService {

    @Autowired
    TodoRepository repository;

    public List<Todo> findAll() {
        return repository.findAll();
    }
    public Todo getById(int id){
        return repository.findById(id).get();
    }
    public Todo insert( Todo todo){
        int id= findAll().getLast().getId();
        todo.setId(id+100);
        if(repository.findByTitle(todo.getTitle())!=null){
            throw new ConflictExp("Title is exest");
        }
        return repository.save(todo);
    }
    public void delete (int id){
        repository.deleteById(id);
    }

}

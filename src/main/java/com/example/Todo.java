/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;


/**
 *
 * @author Mohammad
 */
@Entity
public class Todo {

    @Id
    private int id;
    @NotNull(message = "title is null")
    @Size(min = 3, message = "3")
    private String title;
    private String discreption;
    private long time;

    public Todo(String title, String discreption) {
        time = System.currentTimeMillis();
        this.title = title;
        this.discreption = "";
    }

//    public Todo(String title) {
//        time = System.currentTimeMillis();
//        this.title = title;
//        this.discreption = "hiiiiiiiii";
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDiscreption() {
        return discreption;
    }

    public void setDiscreption(String discreption) {
        this.discreption = discreption;
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.erorr1;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Mohammad
 */
public class NotValid {

    String uri;
    Date timeStamp;
    List<String> Erorrs=new ArrayList<>();

    public NotValid() {
        this.timeStamp = new Date();
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public List<String> getErorrs() {
        return Erorrs;
    }

    public void addErorrs(String erorr) {
        Erorrs.add(erorr);
    }

}

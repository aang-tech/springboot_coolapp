package com.aangtech.springboot.appOne.coolapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class funRestController {

    // expose "/" to return Hello World
    @GetMapping("/")
    public String sayHello(){
        return "Hello WOrld";
    }



}

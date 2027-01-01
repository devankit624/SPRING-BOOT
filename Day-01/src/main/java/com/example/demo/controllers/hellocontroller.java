package com.example.demo.controllers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


// to start Spring Server
// mvnw.cmd spring-boot:run 
@RestController
public class hellocontroller {

    @GetMapping("/hello")
    public String hello() {
        return "<h1> Hello </h1>";
    }
}

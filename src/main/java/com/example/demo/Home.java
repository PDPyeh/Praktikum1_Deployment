package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @GetMapping("/")
    public String Home(){
        return "<h1>Welcome to the Deployment class</h1>"+
                "<p>This is a simpple Spring Boot Application.</p>";
    }
}

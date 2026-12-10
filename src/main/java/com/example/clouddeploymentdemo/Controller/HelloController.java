package com.example.clouddeploymentdemo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello! My Spring Boot application is running in the cloud.";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Render Cloud!";
    }
}
package com.example.clouddeploymentdemo.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestsController {

    @GetMapping("/hellos")
    public String hello() {
        return "Hello from Cloud Deployment!";
    }
}
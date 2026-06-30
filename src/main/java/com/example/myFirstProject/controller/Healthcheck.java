package com.example.myFirstProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Healthcheck {
    @Autowired
    private Environment env;

    @GetMapping("/check")
    public String check() {
        return env.getProperty("spring.mongodb.uri") == null ? "MongoDB is not configured" : "MongoDB is configured";
    }
}

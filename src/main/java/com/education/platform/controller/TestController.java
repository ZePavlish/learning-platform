package com.education.platform.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "Learning Platform is working with H2! " + System.currentTimeMillis();
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to Learning Platform! Go to /test or /h2-console";
    }
}
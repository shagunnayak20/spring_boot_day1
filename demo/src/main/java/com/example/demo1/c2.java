package com.example.demo1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class c2 {
    @GetMapping("/")
    public String hello(){
        return "this is my first class";
    }
    @GetMapping("/home")
    public String home(){
        return "this is my home page";
    }
    @GetMapping("/about")
    public String about(){
        return "this is my about page";
    }
}

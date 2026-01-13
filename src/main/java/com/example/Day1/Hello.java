package com.example.Day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Hello {
    @GetMapping("/")
    public String hello(){

        return "This is the  first line";
    }
    @GetMapping("/second")
    public String second(){
        return "This is the second line";
    }
    @GetMapping("/third")
    public String third(){
        return "This is the third line";
    }
}


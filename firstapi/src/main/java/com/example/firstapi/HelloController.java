package com.example.firstapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String greet(){
        return "hello springboot";
    }
    @GetMapping("about")
    public String aboutus(){
        return "springboot course";
    }

    @GetMapping("home")
    public String lecture(){
        return "java springboot";
    }
}
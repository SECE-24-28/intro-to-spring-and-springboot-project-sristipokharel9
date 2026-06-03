package com.example.firstapi;

import org.springframework.stereotype.Service;

@Service
public class helloService {

    public String greet() {
        return "hello springboot";
    }

    public String aboutus() {
        return "springboot course";
    }

    public String lecture() {
        return "java springboot";
    }
}
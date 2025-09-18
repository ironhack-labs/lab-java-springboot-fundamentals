package com.ironhack.lab_3.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String sayHello() {
        return "Hello World!";
    }

    public String sayHelloName(String name) {
        return "Hello " + name + "!";
    }

    public int add(int num1, int num2) {
        return num1 + num2;
    }

    public int multiply(int num1, int num2) {
        return num1 * num2;
    }
}
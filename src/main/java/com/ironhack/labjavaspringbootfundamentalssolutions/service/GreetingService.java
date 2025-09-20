package com.ironhack.labjavaspringbootfundamentalssolutions.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    // Methods
    public String getGreeting() {
        return "Hello World !";
    }

    public String getGreetingName(String name){
        return "Hello " + name + " !";
    }

    public Double addition(Double num1,Double num2){
        return num1 + num2;
    }

    public Double multiplication(Double num1,Double num2){
        return num1 * num2;
    }
}
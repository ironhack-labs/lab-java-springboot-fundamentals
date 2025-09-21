package com.ironhack.labweek4.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class GreetingController {

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello World";
    }

    @GetMapping("/hello/{name}")
    public String sayHelloName(@PathVariable String name){
        if(name.matches("[a-zA-Z]+")){
            return "Hello " + name + "!";
        }else{
            throw new IllegalArgumentException("Name must contain only letters");
        }
    }

    @GetMapping("/add/{num1}/{num2}")
    public int add(@PathVariable int num1, @PathVariable int num2){
        return num1+num2;
    }

    @GetMapping("multiply/{num1}/{num2}")
    public int multiply(@PathVariable int num1, @PathVariable int num2){
        return num1*num2;
    }
}

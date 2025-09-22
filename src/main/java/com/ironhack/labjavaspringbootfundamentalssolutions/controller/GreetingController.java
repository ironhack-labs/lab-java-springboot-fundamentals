package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

        @GetMapping ("/hello")
        public String greet() {
                return "Hello World! ";
        }
    String name;
    @GetMapping("/hello/{name}")
        public String name(@PathVariable String name){
        if (name ==null || name.isEmpty()){
            throw new IllegalArgumentException ("Field can not be empty!");
        } else if (!name.matches("^[a-zA-Z]+$")){
            throw new IllegalArgumentException ("Name must contain only letters");
        }
        else
        return "Hello " + name;}



    @GetMapping ("/add/{num1}/{num2}")
    public int sum(@PathVariable int num1, @PathVariable int num2){
            int sum=num1 + num2;
            return sum;
    }
    @GetMapping ("multiply/{num1}/{num2}")
    public int product(@PathVariable int num1, @PathVariable int num2){
        int product= num1 * num2;
        return product;
    }
}

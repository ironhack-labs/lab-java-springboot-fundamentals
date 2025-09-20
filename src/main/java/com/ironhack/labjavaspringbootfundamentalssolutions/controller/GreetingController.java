package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import com.ironhack.labjavaspringbootfundamentalssolutions.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

//A GreetingService-service that contains a getGreeting-method

@RestController
public class GreetingController {

    //            Service         variable name of Service
    private final GreetingService greetingService;

    //Constructor for Controller for DI
    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    //Method
    @GetMapping("/hello")
    public String getGreeting(){
        return greetingService.getGreeting();
    }

    @GetMapping("/hello/{name}")
    public String getGreetingName(@PathVariable String name){
        return greetingService.getGreetingName(name);
    }

    @GetMapping("/add/{num1}/{num2}")
    public String addition(@PathVariable Double num1,@PathVariable Double num2){
        Double sum = greetingService.addition(num1,num2);
        return "The sum of this addition is: " + sum;
    }

    @GetMapping("/multiply/{num1}/{num2}")
    public String multiplication(@PathVariable Double num1,@PathVariable Double num2){
        Double multi = greetingService.multiplication(num1,num2);
        return "The product of this multiplication is: " + multi;
    }
}

package com.ironhack.lab_3.controller;

import com.ironhack.lab_3.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    // 1. Simple hello
    @GetMapping("/hello")
    public String sayHello() {
        return greetingService.sayHello();
    }

    // 2. Hello with name
    @GetMapping("/hello/{name}")
    public String sayHelloName(@PathVariable String name) {
        return greetingService.sayHelloName(name);
    }

    // 3. Add two numbers
    @GetMapping("/add/{num1}/{num2}")
    public String add(@PathVariable("num1") int num1, @PathVariable("num2") int num2) {
        return "Sum: " + greetingService.add(num1, num2);
    }

    // 4. Multiply two numbers
    @GetMapping("/multiply/{num1}/{num2}")
    public String multiply(@PathVariable int num1, @PathVariable int num2) {
        return "Product: " + greetingService.multiply(num1, num2);
    }
}

package com.springbootfundamentals.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    @GetMapping("/hello/{name}")
    public String helloName(@PathVariable String name) {
        return "Hello " + name + "!";
    }

    @GetMapping("/add/{num1}/{num2}")
    public String add(@PathVariable double num1, @PathVariable double num2) {
        double result = num1 + num2;
        return num1 + " + " + num2 + " = " + result;
    }

    @GetMapping("/multiply/{num1}/{num2}")
    public String multiply(@PathVariable double num1, @PathVariable double num2) {
        double result = num1 * num2;
        return num1 + " * " + num2 + " = " + result;
    }
}
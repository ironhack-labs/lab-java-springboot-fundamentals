package com.ironhack.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para los endpoints básicos de saludo y operaciones matemáticas.
 */
@RestController
public class GreetingController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello World!";
    }

    @GetMapping("/hello/{name}")
    public String sayHelloToName(@PathVariable String name) {
        return "Hello " + name + "!";
    }

    @GetMapping("/add/{num1}/{num2}")
    public String addNumbers(@PathVariable double num1, @PathVariable double num2) {
        return "Result: " + (num1 + num2);
    }

    @GetMapping("/multiply/{num1}/{num2}")
    public String multiplyNumbers(@PathVariable double num1, @PathVariable double num2) {
        return "Result: " + (num1 * num2);
    }
}
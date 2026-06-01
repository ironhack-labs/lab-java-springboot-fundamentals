package com.ironhack.lab.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * GreetingController — Handles basic greeting and math endpoints.
 * Task 2 of the lab.
 */
@RestController
public class GreetingController {

    /**
     * GET /hello
     * Returns a static greeting message.
     */
    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    /**
     * GET /hello/{name}
     * Returns a personalized greeting using a path variable.
     */
    @GetMapping("/hello/{name}")
    public String helloName(@PathVariable String name) {
        return "Hello " + name + "!";
    }

    /**
     * GET /add/{num1}/{num2}
     * Returns the sum of two numbers.
     */
    @GetMapping("/add/{num1}/{num2}")
    public String add(@PathVariable double num1, @PathVariable double num2) {
        return num1 + " + " + num2 + " = " + (num1 + num2);
    }

    /**
     * GET /multiply/{num1}/{num2}
     * Returns the product of two numbers.
     */
    @GetMapping("/multiply/{num1}/{num2}")
    public String multiply(@PathVariable double num1, @PathVariable double num2) {
        return num1 + " x " + num2 + " = " + (num1 * num2);
    }
}

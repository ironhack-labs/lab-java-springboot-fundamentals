package com.example.greetingcontroller.GreetingController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    // Endpoint: /hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello World!";
    }

    // Endpoint: /hello/{name}
    @GetMapping("/hello/{name}")
    public String helloName(@PathVariable String name) {
        return "Hello !";
    }

    // Endpoint: /add/{num1}/{num2}
    @GetMapping("/add/{num1}/{num2}")
    public int add(@PathVariable int num1, @PathVariable int num2) {
        return num1 + num2;
    }

    // Endpoint: /multiply/{num1}/{num2}
    @GetMapping("/multiply/{num1}/{num2}")
    public int multiply(@PathVariable int num1, @PathVariable int num2) {
        return num1 * num2;
    }
}
package com.example.WeatherClock;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
class GreetingController {


    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }

    @GetMapping("/hello/{Paul}")
    public String sayHelloToPaul(@PathVariable String Paul) {
        return "Hello, " + Paul + "!";
    }

    @GetMapping("/add/{num1}/{num2}")
    public String add(@PathVariable int num1, @PathVariable int num2) {
        int result = num1 + num2;
        return "The sum is: " + result;
    }

    @GetMapping("/multiply/{num1}/{num2}")
    public String multiplyPath(@PathVariable int num1, @PathVariable int num2) {
        int result = num1 * num2;
        return "The product is: " + result;
    }
}

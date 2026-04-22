package Controllers;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
@Component
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class GreetingController {

    @GetMapping("/hello")
    public String sayHello() {
        Logger myLogger = Logger.getLogger("GreetingController hello");
        myLogger.info("Saying Hello! :D");
        return "Hello World!";
    }

    @GetMapping("/hello/{name}")
    public String sayHelloName(@PathVariable String name) {
        Logger myLogger = Logger.getLogger("GreetingController hello with name");
        myLogger.info("Saying Hello with username! :D");
        return "Hello " + name;
    }

    @GetMapping("/add/{num1}/{num2}")
    public int add(@PathVariable int num1, @PathVariable int num2) {
        Logger myLogger = Logger.getLogger("GreetingController number add");
        myLogger.info("Adding two numbers! :D");

        return num1 + num2;
    }

    @GetMapping("/multiply/{num1}/{num2}")
    public int multiply(@PathVariable int num1, @PathVariable int num2) {
        Logger myLogger = Logger.getLogger("GreetingController multiplying number");
        myLogger.info("Multiplying numbers! :D");

        return num1 * num2;

    }
}

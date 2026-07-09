package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // http://localhost:8080/hello
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }

    // http://localhost:8080/greet/John
    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    // http://localhost:8080/search?query=spring
    @GetMapping("/search")
    public String search(@RequestParam(defaultValue = "none") String query) {
        return "You searched for: " + query;
    }
}

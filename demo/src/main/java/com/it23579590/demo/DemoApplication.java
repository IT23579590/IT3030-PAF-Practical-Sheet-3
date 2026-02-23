package com.it23579590.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

@GetMapping("/greet/{name}")
public String greetWithMessage(
        @PathVariable String name,
        @RequestParam(required = false) String message) {

    if (message != null && !message.isEmpty()) {
        return "Hello " + name + "! " + message;
    } else {
        return "Hello " + name + "! Welcome to Spring Boot!";
    }
}




}


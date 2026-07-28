package com.jenkinsplatform.jenkins_platform;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OpenController {


    private static final Logger log = LoggerFactory.getLogger(OpenController.class);

    @GetMapping
    public ResponseEntity<?> openEndpoint() {
        log.error("Open endpoint accessed without authentication.");
        return ResponseEntity.ok("Spring boot application is running! This is an open endpoint accessible without authentication.");
    }

    @GetMapping(value = "/hi")
    public ResponseEntity<?> hi(){
        log.error("Hi endpoint accessed without authentication.");
        return ResponseEntity.ok("Hi there! This is an open endpoint accessible without authentication.");
    }


    @GetMapping(value = "/hello")
    public ResponseEntity<?> anotherOpenEndpoint() {
        log.error("Hello endpoint accessed without authentication.");
        return ResponseEntity.ok("Hello! This is another open endpoint accessible without authentication.");
    }

    @GetMapping(value = "/greet")
    public String greet() {
        log.error("Greet endpoint accessed without authentication.");
        return "Greetings from the open endpoint!";
    }

    @PostMapping(value = "/add/{a}/{b}")
    public ResponseEntity<?> addNumbers(@PathVariable int a,@PathVariable int b) {
        log.error("Add endpoint accessed without authentication.");
        int sum = a + b;
        return ResponseEntity.ok("The sum of " + a + " and " + b + " is: " + sum);
    }

}

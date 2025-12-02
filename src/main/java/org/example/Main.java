package org.spring;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Main {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Manual Spring Boot Setup!";
    }
}
package main.java.org.skypro.counter.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CounterController {
    @GetMapping
    public String hello() {
        return "Hello, world!";
    }
}

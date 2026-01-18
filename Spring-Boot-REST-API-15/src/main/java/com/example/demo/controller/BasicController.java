package com.example.demo.controller;

import com.example.demo.service.BasicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BasicController {

    @Autowired
    private BasicService service;

    @GetMapping("/welcome")
    public String welcome() {
        return service.welcome();
    }

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return service.add(a, b);
    }

    @GetMapping("/evenodd/{num}")
    public String evenOdd(@PathVariable int num) {
        return service.evenOdd(num);
    }

    @GetMapping("/age/{age}")
    public String age(@PathVariable int age) {
        return service.ageCategory(age);
    }

    @GetMapping("/grade/{marks}")
    public String grade(@PathVariable int marks) {
        return service.grade(marks);
    }

    @GetMapping("/celsius-to-fahrenheit/{celsius}")
    public double convert(@PathVariable double celsius) {
        return service.celsiusToFahrenheit(celsius);
    }

    @GetMapping("/reverse/{text}")
    public String reverse(@PathVariable String text) {
        return service.reverse(text);
    }

    @GetMapping("/palindrome/{word}")
    public String palindrome(@PathVariable String word) {
        return service.palindrome(word);
    }

    @GetMapping("/factorial/{num}")
    public long factorial(@PathVariable int num) {
        return service.factorial(num);
    }

    @GetMapping("/prime/{num}")
    public String prime(@PathVariable int num) {
        return service.prime(num);
    }

    @GetMapping("/discount")
    public double discount(@RequestParam double price, @RequestParam double discount) {
        return service.discount(price, discount);
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        return service.login(username, password);
    }

    @GetMapping("/interest")
    public double interest(@RequestParam double p,
                           @RequestParam double r,
                           @RequestParam double t) {
        return service.interest(p, r, t);
    }

    @PostMapping("/wordcount")
    public int wordCount(@RequestBody String text) {
        return service.wordCount(text);
    }

    @GetMapping("/max")
    public int max(@RequestParam int a,
                   @RequestParam int b,
                   @RequestParam int c) {
        return service.max(a, b, c);
    }
}

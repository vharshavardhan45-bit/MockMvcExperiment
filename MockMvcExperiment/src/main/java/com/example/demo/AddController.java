package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class AddController {

    @GetMapping("/ms1/add")
    public String add(@RequestParam int a,
                      @RequestParam int b) {

        int sum = a + b;

        return "MS 1 - Additon = " + sum;
    }
}
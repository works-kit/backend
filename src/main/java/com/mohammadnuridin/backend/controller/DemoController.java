
package com.mohammadnuridin.backend.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class DemoController {

    @GetMapping("/home")
    public String hello() {
        return "Hello, World!";
    }
}

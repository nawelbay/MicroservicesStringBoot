package com.library.microserviceb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    @GetMapping("/api/b/message")
    public String messageFromB() {
        return "Hello from Service B (message from Service B)";
    }
}

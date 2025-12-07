package com.library.microservicea.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@RestController
public class GreetingController {

    private final RestTemplate restTemplate;

    @Value("${service-b.url}")
    private String serviceBUrl;

    public GreetingController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/api/start")
    public String messageFromA() {
        return "Hello I'm fine ";
    }
    @GetMapping("/api/a/hello")
    public Map<String, String> hello() {
        // Call Service B
        String messageFromB = restTemplate.getForObject(serviceBUrl + "/api/b/message", String.class);

        Map<String, String> response = new HashMap<>();
        response.put("fromServiceA", "Hello from Service A");
        response.put("fromServiceB", messageFromB);
        return response;
    }
}

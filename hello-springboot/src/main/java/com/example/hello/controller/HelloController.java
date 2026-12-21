package com.example.hello.controller;

import com.example.hello.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @Autowired
    private HelloService helloService;

    @GetMapping("/hello")
    public Map<String, Object> hello() {
        return Map.of(
                "message", helloService.buildMessage(),
                "status", "ok"
        );
    }
}

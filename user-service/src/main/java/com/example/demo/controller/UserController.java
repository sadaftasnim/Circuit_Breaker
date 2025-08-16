package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/user")
    public String printMsg() {
        return "Hello from user-service!";
    }
}

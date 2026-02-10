package com.sparta.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class HelloController {

    @GetMapping("/api/hello")
    @ResponseBody
    public String sayHello() {
        return "Hello, world!";
    }

    @PostMapping("/api/hello")
    @ResponseBody
    public String sayPostHello() {
        return "POST: Hello!";
    }

    @PutMapping("/api/hello")
    @ResponseBody
    public String sayPutHello() {
        return "PUT: hello!";
    }

    @DeleteMapping("/api/hello")
    @ResponseBody
    public String sayDeleteHello() {
        return "DELETE: hello";
    }

}

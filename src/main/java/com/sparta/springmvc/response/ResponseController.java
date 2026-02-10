package com.sparta.springmvc.response;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/json/string")
public class ResponseController {
    @GetMapping("/danbi")
    public String getString() {
        return "{\"name\": \"Danbi\", \"age\": 3213 }";
    }

    @GetMapping("/class")
    public Star getStar() {
        return new Star("Robbie", 90);
    }
}

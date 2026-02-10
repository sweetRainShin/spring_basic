package com.sparta.springmvc.html;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/html")
public class HtmlController {

    private static long visitCount = 0;

    @GetMapping("/static-hello")
    public String hello() {
        return "hello.html";
    }

    @GetMapping("/redirect")
    public String htmlStatic() {
        return "redirect:/hello.html";
    }

    @GetMapping("/hello")
    public String htmlThymeleaf() {
        return "hello";
    }

    @GetMapping("/visit-count")
    public String visitPage(Model model) {
        visitCount++;
        model.addAttribute("visitCount", visitCount);
        return "visitPage";
    }
}

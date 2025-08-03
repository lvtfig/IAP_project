package pl.lj.iap_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    @GetMapping("")
    public String redirectToHello() {
        return "redirect:/hello";
    }

    @GetMapping("/hello")
    public String showHelloPage() {
        System.out.println("Ładowanie hello.jsp");
        return "hello";
    }

}


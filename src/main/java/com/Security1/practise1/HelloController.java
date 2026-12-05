package com.Security1.practise1;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String getMessage(){
        return "Chal gaya bhai";
    }
}

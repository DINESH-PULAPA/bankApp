package com.dinesh.bankapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/bank/welcome")
    public String welcome()
    {
        return "welcome to dinesh bank application";
    }


}

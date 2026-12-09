package com.dinesh.bankapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    @GetMapping("/bank/account")
    public AccountResponse account()
    {
        Account c = new Account(12345678912l,"Dinesh",10000);
        return new AccountResponse(c.getAccountNumber(),c.getHolderName());
    }

    @PostMapping("/bank/account")
    public String account(@RequestBody CreateAccountRequest request)
    {
        return "Account Created for "+request.getHolderName()+" with balance " + request.getInitialBalance();
    }
}

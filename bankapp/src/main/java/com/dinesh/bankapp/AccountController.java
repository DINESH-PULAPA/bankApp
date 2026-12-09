package com.dinesh.bankapp;

import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/bank/account/{accountNumber}")
    public String fetchAccount(@PathVariable long accountNumber)
    {
        return "Fetching Account " + accountNumber;
    }

    @GetMapping("/bank/transactions")
    public String fetchTransaction(@RequestParam(defaultValue = "all") String type)
    {
        return "Showing " +type+ " transactions";
    }

}

package com.dinesh.bankapp;

import org.springframework.stereotype.Service;

@Service
public class AccountService {

    public String createAccount(String holderName, double initialBalance)
    {
        if(initialBalance < 500)
        {
            return "Minimum opening balance is 500";
        }
        return "Account created for "+holderName+" with balance "+initialBalance;
    }
}

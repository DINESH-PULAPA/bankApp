package com.dinesh.bankapp;

public class CreateAccountRequest {
    private String holderName;
    private double initialBalance;

    public  CreateAccountRequest(){ }

    public void setHolderName(String holderName)
    {
        this.holderName = holderName;
    }
    public String getHolderName()
    {
        return holderName;
    }

    public  void setInitialBalance(double initialBalance)
    {
        this.initialBalance = initialBalance;
    }
    public double getInitialBalance()
    {
        return initialBalance;
    }
}

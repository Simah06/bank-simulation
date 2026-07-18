package com.banksim.protocol;

public class Request {
    private String Command;
    private String accountNumber;
    private double amount;

    public Request(String Command,String accountNumber, double amount){
        this.Command = Command;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    public String getCommand(){
        return Command;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public double getAmount(){
        return amount;
    }



}

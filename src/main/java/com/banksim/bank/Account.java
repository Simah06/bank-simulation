package com.banksim.bank;

public abstract class Account {
    protected double balance;
    private String accountHolder;
    private String accountNumber;

    public Account(String accountNumber, String accountHolder, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public String getAccountHolder(){
        return accountHolder;
    }

    public void close(){
        balance = 0;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

}

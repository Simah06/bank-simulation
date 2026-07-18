package com.banksim.bank;

public class CheckingAccount extends Account{

    public CheckingAccount(String accountNumber, String accountHolder, double balance){
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void deposit(double amount){
        if(amount < 0) {
            throw new IllegalArgumentException("balance must be greater than 0 ");
        }
        balance += amount;
    }

    @Override
    public void withdraw(double amount){
        if(amount > balance || amount < 0){
            throw new IllegalArgumentException("balance must be greater than 0 and less than or equals to balance");
        }
        balance -= amount;
    }

}

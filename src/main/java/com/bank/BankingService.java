package com.bank;
 
public class BankingService {
    private double balance = 10000;
 
    public double deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid deposit");
        balance += amount;
        return balance;
    }
 
    public double withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Invalid withdrawal");
        balance -= amount;
        return balance;
    }
 
    public double checkBalance() {
        return balance;
    }
}

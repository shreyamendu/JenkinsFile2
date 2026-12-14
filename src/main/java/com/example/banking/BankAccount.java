package com.example.banking;
 
public class BankAccount {
 
    private int balance;
 
    // Constructor: Create account with opening balance
    public BankAccount(int openingBalance) {
 
        if (openingBalance < 0) {
            throw new IllegalArgumentException(
                "Opening balance cannot be negative"
            );
        }
 
        this.balance = openingBalance;
    }
 
    // Method 1: Deposit money
    public void deposit(int amount) {
 
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero"
            );
        }
 
        balance = balance + amount;
    }
 
    // Method 2: Withdraw money
    public void withdraw(int amount) {
 
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero"
            );
        }
 
        if (amount > balance) {
            throw new IllegalArgumentException(
                "Insufficient balance"
            );
        }
 
        balance = balance - amount;
    }
 
    //
 

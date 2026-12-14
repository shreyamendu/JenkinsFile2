package com.example.banking;
 
public class BankingApp {
 
    public static void main(String[] args) {
 
        BankAccount account = new BankAccount(1000);
 
        account.deposit(500);
        account.withdraw(200);
 
        System.out.println(
            "Banking demo balance: " + account.getBalance()
        );
    }
}

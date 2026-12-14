package com.example.banking;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class BankAccountTest {
 
    // Test Case 1: Verify Deposit
    @Test
    public void testDeposit() {
 
        BankAccount account = new BankAccount(1000);
 
        account.deposit(500);
 
        assertEquals(1500, account.getBalance());
    }
 
    // Test Case 2: Verify Withdrawal
    @Test
    public void testWithdraw() {
 
        BankAccount account = new BankAccount(1000);
 
        account.withdraw(200);
 
        assertEquals(800, account.getBalance());
    }
 
    // Test Case 3: Insufficient Balance
    @Test
    public void testInsufficientBalance() {
 
        BankAccount account = new BankAccount(100);
 
        assertThrows(
            IllegalArgumentException.class,
            () -> account.withdraw(200)
        );
    }
 
    // Test Case 4: Invalid Deposit
    @Test
    public void testInvalidDeposit() {
 
        BankAccount account = new BankAccount(1000);
 
        assertThrows(
            IllegalArgumentException.class,
            () -> account.deposit(-500)
        );
    }
}

package com.bank;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class BankingServiceTest {
    @Test void testDeposit() {
        assertEquals(15000, new BankingService().deposit(5000));
    }
    @Test void testWithdrawal() {
        assertEquals(8000, new BankingService().withdraw(2000));
    }
    @Test void testBalance() {
        assertEquals(10000, new BankingService().checkBalance());
    }
    @Test void testInvalidWithdrawal() {
        assertThrows(IllegalArgumentException.class,
            () -> new BankingService().withdraw(20000));
    }
}
 

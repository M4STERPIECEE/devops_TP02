package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    Account acc;

    @BeforeEach
    void setUp() {
        acc = new Account("Fanny Judicaël", 270000);
    }

    @AfterEach
    void tearDown() {
        acc = null;
    }

    @Test
    void testCreditAccount() {
        int result = acc.creditAccount(30000);
        assertEquals(300000, result);
    }

    @Test
    void testDebitAccount() {
        int result = acc.debitAccount(100000);
        assertEquals(170000, result);
    }

    @Test
    void testIsufficientBalance() {
        int result = acc.debitAccount(280000);
        assertEquals(270000, result);
    }
}
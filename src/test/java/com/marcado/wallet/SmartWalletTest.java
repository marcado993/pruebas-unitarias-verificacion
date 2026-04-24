package com.marcado.wallet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmartWalletTest {

    private SmartWallet wallet;

    @BeforeEach
    void setUp() {
        wallet = new SmartWallet("Standard");
    }

    @Test
    void shouldDepositValidAmount() {
        boolean result = wallet.deposit(50.0);

        assertTrue(result);
        assertEquals(50.0, wallet.getBalance());
    }

    @Test
    void shouldApplyCashbackForDepositGreaterThan100() {
        boolean result = wallet.deposit(200.0);

        assertTrue(result);
        assertEquals(202.0, wallet.getBalance());
    }

    @Test
    void shouldWithdrawValidAmount() {
        wallet.deposit(200.0);

        boolean result = wallet.retiro(100.0);

        assertTrue(result);
        assertEquals(102.0, wallet.getBalance());
        assertTrue(wallet.isActive());
    }
}

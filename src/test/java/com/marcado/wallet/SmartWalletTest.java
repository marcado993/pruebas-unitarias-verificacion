package com.marcado.wallet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmartWalletTest {

    private SmartWallet billetera;

    @BeforeEach
    void setUp() {
        billetera = new SmartWallet("Standard");
    }

    @Test
    void debeDepositarMontoValido() {
        boolean resultado = billetera.deposit(50.0);

        assertTrue(resultado);
        assertEquals(50.0, billetera.getBalance());
    }

    @Test
    void debeAplicarCashbackAlDepositarMasDeCien() {
        boolean resultado = billetera.deposit(200.0);

        assertTrue(resultado);
        assertEquals(202.0, billetera.getBalance());
    }

    @Test
    void debeRetirarMontoValido() {
        billetera.deposit(200.0);

        boolean resultado = billetera.retiro(100.0);

        assertTrue(resultado);
        assertEquals(102.0, billetera.getBalance());
        assertTrue(billetera.isActive());
    }

    @Test
    void debeDesactivarBilleteraAlQuedarEnCero() {
        billetera.deposit(50.0);

        boolean resultado = billetera.retiro(50.0);

        assertTrue(resultado);
        assertEquals(0.0, billetera.getBalance());
        assertTrue(!billetera.isActive());
    }

    @Test
    void debePermitirDepositoExactoDeCienSinCashback() {
        boolean resultado = billetera.deposit(100.0);

        assertTrue(resultado);
        assertEquals(100.0, billetera.getBalance());
    }

    @Test
    void debePermitirSaldoExactoDeCincoMil() {
        boolean resultado = true;
        for (int i = 0; i < 50; i++) {
            resultado = billetera.deposit(100.0) && resultado;
        }

        assertTrue(resultado);
        assertEquals(5000.0, billetera.getBalance());
    }

    @Test
    void debeRechazarDepositoNegativo() {
        boolean resultado = billetera.deposit(-10.0);

        assertTrue(!resultado);
        assertEquals(0.0, billetera.getBalance());
    }

    @Test
    void debeRechazarRetirosInvalidosYSaldoInsuficiente() {
        boolean retiroCero = billetera.retiro(0.0);
        boolean retiroNegativo = billetera.retiro(-5.0);

        billetera.deposit(50.0);
        boolean retiroSinSaldoSuficiente = billetera.retiro(100.0);

        assertTrue(!retiroCero);
        assertTrue(!retiroNegativo);
        assertTrue(!retiroSinSaldoSuficiente);
        assertEquals(50.0, billetera.getBalance());
    }
}

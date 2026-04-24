package com.marcado.wallet;

public class SmartWallet {
    private static final double STANDAR_BALANCE = 5000.0;
    private static final double CashbackCasoBase = 100.0;
    private static final double Cashnback = 0.01;

    private double balance;
    private final String userType;
    private boolean active;

    public SmartWallet(String userType) {
        this.userType = userType;
        this.balance = 0.0;
        this.active = true;
    }

    public boolean deposit(double monto) {
        if (monto <= 0) {
            return false;
        }

        double creditedmonto = monto;
        if (monto > CashbackCasoBase) {
            creditedmonto += monto * Cashnback;
        }

        if (isStandardUser() && (balance + creditedmonto) > STANDAR_BALANCE) {
            return false;
        }

        balance += creditedmonto;
        active = true;
        return true;
    }

    public boolean withdraw(double amount) {
        return retiro(amount);
    }

    public boolean retiro(double monto) {
        if (monto <= 0) {
            return false;
        }

        if (monto > balance) {
            return false;
        }

        balance -= monto;
        if (balance == 0.0) {
            active = false;
        }
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    public String getUserType() {
        return userType;
    }

    private boolean isStandardUser() {
        return "Standard".equalsIgnoreCase(userType);
    }
}

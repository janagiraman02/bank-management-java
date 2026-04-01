package com.bank;

public class Account {
    public int accountId;
    public double balance;
    public String type;

    public Account(int accountId, double balance, String type) {
        this.accountId = accountId;
        this.balance = balance;
        this.type = type;
    }
}
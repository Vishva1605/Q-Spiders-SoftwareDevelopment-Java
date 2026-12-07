package com.practice.projects.bank_accounts;

public interface Account {
    public abstract void deposit(double d);
    public abstract void withdraw(double d);
    public abstract void checkBalance();
}
